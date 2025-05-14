package affichage;

import donjon.*;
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

        GestionTour gestionTour = new GestionTour(tousLesCombattants);

        boolean partieEnCours = true;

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
                        Combattants cible = choisirCible(gestionTour, combattant);
                        if (cible != null) {
                            gestionTour.attaquer(combattant, cible);
                            actionsRestantes--;
                        }
                        break;
                    case 3:
                        if (combattant.getType().equals("p")) {
                            Personnage p = (Personnage) combattant;
                            gestionTour.ramasserEquipement(p, null); // Remplacer null par équipement sur la case si dispo
                            actionsRestantes--;
                        } else {
                            System.out.println("Les monstres ne ramassent pas d’équipement.");
                        }
                        break;
                    case 4:
                        if (combattant.getType().equals("p")) {
                            Personnage p = (Personnage) combattant;
                            gestionTour.equiper(p);
                            actionsRestantes--;
                        } else {
                            System.out.println("Les monstres ne s’équipent pas.");
                        }
                        break;
                    case 5:
                        actionsRestantes = 0;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }

                // TODO : afficher la carte mise à jour
                donjon.afficher();
            }

            gestionTour.passerAuProchainTour();

            partieEnCours = !verifierFinPartie(gestionTour);
        }

        System.out.println("Fin de la partie !");
    }

    private Combattants choisirCible(GestionTour gestionTour, Combattants attaquant) {
        System.out.println("Choisissez une cible à attaquer :");

        ArrayList<Combattants> ennemis = new ArrayList<>();
        for (Combattants c : gestionTour.getCombattants()) {
            if (!c.equals(attaquant) && !c.estMort()) {
                if (!c.getType().equals(attaquant.getType())) {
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
            System.out.println((i + 1) + ". " + e.getNom() + " (PV: " + e.getPointsDeVie() + ")");
        }

        int choix = scanner.nextInt();
        scanner.nextLine(); // consomme \n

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
