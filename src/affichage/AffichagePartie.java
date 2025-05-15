package affichage;

import donjon.*;
import equipements.Equipement;
import personnages.Personnage;
import monstres.Monstre;
import java.util.ArrayList;
import java.util.Scanner;

public class AffichagePartie {
    private Scanner scanner;
    private Donjon donjon;
    private Carte carte;
    private ArrayList<Personnage> personnages;
    private ArrayList<Monstre> monstres;

    public AffichagePartie(Scanner scanner, Donjon donjon, Carte carte, ArrayList<Personnage> personnages, ArrayList<Monstre> monstres) {
        this.scanner = scanner;
        this.donjon = donjon;
        this.carte = carte;
        this.personnages = personnages;
        this.monstres = monstres;
    }

    public void demarrerPartie() {
        ArrayList<Combattants> tousLesCombattants = new ArrayList<>();
        tousLesCombattants.addAll(personnages);
        tousLesCombattants.addAll(monstres);

        GestionTour gestionTour = new GestionTour(tousLesCombattants, carte, scanner);

        boolean partieEnCours = true;

        System.out.println("\n=== Début du tour ===");
        donjon.afficher();

        while (partieEnCours) {
            Combattants combattant = gestionTour.getCombattantActuel();

            System.out.println("\n----------------------------------------");
            System.out.println("C'est au tour de : " + combattant.getNom());
            System.out.println("Points de vie : " + combattant.getPointsDeVie());

            int actionsRestantes = 3;
            while (actionsRestantes > 0) {
                System.out.println("Actions restantes : " + actionsRestantes);
                System.out.println("1. Se déplacer");
                System.out.println("2. Attaquer");
                System.out.println("3. Ramasser un équipement");
                System.out.println("4. S'équiper");
                System.out.println("5. Fin du tour");

                int choix = scanner.nextInt();
                scanner.nextLine(); // pour consommer le retour à la ligne

                switch (choix) {
                    case 1:
                        gestionTour.seDeplacer(combattant);
                        actionsRestantes--;
                        break;
                    case 2:
                        Combattants cible = choisirCible(gestionTour, combattant, scanner);
                        if (cible != null) {
                            gestionTour.attaquer(combattant, cible);
                            actionsRestantes--;
                        }
                        break;
                    case 3:
                        if (combattant.getType().equals("p")) {
                            Personnage p = (Personnage) combattant;
                            int x = p.getX();
                            int y = p.getY();
                            Case c = carte.getCase(x,y);
                            Affichable contenu = c.getContenu();

                            if (contenu != null && contenu.getType().equals("eq")) {
                                Equipement e = (Equipement) contenu;
                                gestionTour.ramasserEquipement(p, e);
                                carte.viderCase(x,y);
                            }
                            else {
                                gestionTour.ramasserEquipement(p,null);
                            }

                            actionsRestantes--;
                        }
                        else {
                            System.out.println("Les monstres ne ramassent pas d’équipement.");
                        }
                        break;
                    case 4:
                        if (combattant.getType().equals("p")) {
                            Personnage p = (Personnage) combattant;
                            gestionTour.equiper(p);
                            actionsRestantes--;
                        }
                        else {
                            System.out.println("Les monstres ne s’équipent pas.");
                        }
                        break;
                    case 5:
                        gestionTour.passerAuProchainTour();
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }

                donjon.afficher();
            }

            gestionTour.passerAuProchainTour();

            partieEnCours = !verifierFinPartie(gestionTour);
        }

        System.out.println("Fin de la partie !");
    }

    // choisir une cible à attaquer parmi les ennemis à portée
    private Combattants choisirCible(GestionTour gestionTour, Combattants attaquant, Scanner scanner) {
        System.out.println("Choisissez une cible à attaquer :");

        // recup portée d'attaque de l'attaquant
        int portee = 0;
        if (attaquant.getType().equals("p") && ((Personnage)attaquant).getArmeEquipee() != null) {
            portee = ((Personnage)attaquant).getArmeEquipee().getPortee();
        }
        else if (attaquant.getType().equals("m")) {
            portee = ((Monstre)attaquant).getPorteeAttaque();
        }
        else {
            portee = 1;
        }

        // Liste des ennemis à portée
        ArrayList<Combattants> ennemis = new ArrayList<>();
        for (Combattants c : gestionTour.getCombattants()) {
            if (!c.equals(attaquant) && !c.estMort() && !c.getType().equals(attaquant.getType())) {
                // Vérification de la portée
                int dx = attaquant.getX() - c.getX();
                int dy = attaquant.getY() - c.getY();

                // on peut aller vers la gauche et la droite
                if (dx < 0) {
                    dx = -dx;
                }
                if (dy < 0) {
                    dy = -dy;
                }

                // Vérification de la portée
                if (dx <= portee && dy <= portee) {
                    ennemis.add(c);
                }
            }
        }

        if (ennemis.isEmpty()) {
            System.out.println("Aucune cible disponible !");
            return null;
        }

        for (int i = 0; i < ennemis.size(); i++) {
            Combattants e = ennemis.get(i);
            System.out.println((i + 1) + ". " + e.getNom() + " (PV: " + e.getPointsDeVie() + ", Pos: " + e.getX() + "," + e.getY() + ")");
        }

        System.out.print("Votre choix : ");
        int choix = scanner.nextInt();
        scanner.nextLine();

        if (choix >= 1 && choix <= ennemis.size()) {
            return ennemis.get(choix - 1);
        } else {
            System.out.println("Choix invalide.");
            return null;
        }
    }

    private boolean verifierFinPartie(GestionTour gestionTour) {
        boolean personnagesVivants = false;
        boolean monstresVivants = false;

        for (Combattants c : gestionTour.getCombattants()) {
            if (!c.estMort()) {
                if (c.getType().equals("p")) {
                    personnagesVivants = true;
                } else {
                    monstresVivants = true;
                }
            }
        }

        if (!personnagesVivants) {
            System.out.println("Tous les personnages sont morts. Partie perdue !");
            return true;
        }

        if (!monstresVivants) {
            System.out.println("Tous les monstres sont morts. Partie gagnée !");
            return true;
        }

        return false;
    }
}
