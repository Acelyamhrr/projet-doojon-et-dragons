package donjon;

import equipements.Equipement;
import monstres.Monstre;
import personnages.Personnage;

import java.util.Random;

import java.util.ArrayList;
import java.util.Scanner;

public class GestionTour {
    private ArrayList<Combattants> combattants;
    private int indexActuel;
    private Random random;
    private Scanner scanner;
    private Carte carte;

    public GestionTour(ArrayList<Combattants> combattants, Carte carte, Scanner scanner) {
        this.combattants = combattants;
        this.scanner = scanner;
        this.random = new Random();
        this.indexActuel = 0;
        this.carte = carte;

        // trier les combattants par initiative
        genererInitiative();
    }

    // tri à bulle pour trier par initiative
    private void genererInitiative() {
        for (Combattants c : combattants) {
            int initiative = random.nextInt(20) + 1 + c.getDexterite();
            c.setInitiative(initiative);
        }

        for (int i = 0; i < combattants.size() - 1; i++) {
            for (int j = 0; j < combattants.size() - 1 - i; j++) {
                if (combattants.get(j).getInitiative() < combattants.get(j + 1).getInitiative()) {
                    Combattants temp = combattants.get(j);
                    combattants.set(j, combattants.get(j + 1));
                    combattants.set(j + 1, temp);
                }
            }
        }
    }

    public void seDeplacer(Combattants combattant) {
        int distanceMax = combattant.getVitesse() / 3;
        int x = combattant.getX();
        int y = combattant.getY();

        System.out.println(combattant.getNom() + ", vous pouvez vous déplacer jusqu’à " + distanceMax + " cases.");
        ArrayList<int[]> casesAccessibles = new ArrayList<>();

        // Parcourir les cases dans le carré autour du combattant
        for (int dx = -distanceMax; dx <= distanceMax; dx++) {      // on parcourt le diamètre
            for (int dy = -distanceMax; dy <= distanceMax; dy++) {
                int nx = x + dx;
                int ny = y + dy;

                // Vérifie qu'on reste dans la carte
                if (carte.dansLimites(nx,ny)) {
                    Case c = carte.getCase(nx, ny);
                    if (!c.estObstacle() && (c.getContenu() == null || c.getContenu().getType().equals("eq"))) {
                        casesAccessibles.add(new int[]{nx, ny});
                        System.out.println("- Case disponible : (" + nx + ", " + ny + ")");
                    }
                }
            }
        }
        if (casesAccessibles.isEmpty()) {
            System.out.println("Aucune case accessible !");
            return;
        }
        System.out.print("Entrez la coordonnées X de la case choisie : ");
        int choixX = scanner.nextInt();
        System.out.print("Entrez la coordonnées Y de la case choisie : ");
        int choixY = scanner.nextInt();

        boolean valide = false;
        for (int[] coord : casesAccessibles) {
            if (coord[0] == choixX && coord[1] == choixY) {
                valide = true;
                break;
            }
        }

        if (!valide) {
            System.out.println("Déplacement invalide !");
            return;
        }

        Case caseChoisie = carte.getCase(choixX, choixY);
        Affichable contenu = caseChoisie.getContenu();

        if (contenu != null && contenu.getType().equals("eq")) {
            System.out.println("La case où vous voulez aller contient un équipement : " + contenu.getAffichage());
            System.out.println("Voulez-vous l'équiper ? (o/n) : ");
            String reponse = scanner.next();

            if (reponse.equals("O") || reponse.equals("o")) {
                if (combattant.getType().equals("p")) {
                    Personnage p = (Personnage) combattant;     // on recup le perso qui veux se deplacer sur la case
                    Equipement equipement = (Equipement) contenu;       // on recup l'équipement qu'il y a deja sur la case

                    // On vide la case de l'équipement
                    carte.viderCase(choixX, choixY);

                    // On déplace d'abord le personnage
                    carte.getCase(x, y).retirerCombattant();
                    p.setPosition(choixX, choixY);
                    carte.ajouterAffichable(p);

                    // On ramasse et équipe
                    p.ajouterEquipement(equipement);
                    p.equiper(equipement);

                    // on rajoute le perso à la carte
                    carte.ajouterAffichable(p);
                    carte.ajouterAffichable(equipement); // on rajoute l'équipement à la carte en invisible

                    System.out.println(p.getNom() + " a équipé " + equipement.getNom() + " et a dépensé une action.");
                    System.out.println(combattant.getNom() + " s'est déplacé en (" + choixX + ", " + choixY + ")");
                } else if (combattant.getType().equals("m")) {
                    Monstre m = (Monstre) combattant;
                    Equipement equipement = (Equipement) contenu;
                    System.out.println("Seuls les personnages peuvent équiper des objets.");

                    // On vide la case de l'équipement
                    carte.viderCase(choixX, choixY);

                    // On déplace d'abord le personnage
                    carte.getCase(x, y).retirerCombattant();
                    m.setPosition(choixX, choixY);
                    carte.ajouterAffichable(m);

                    // on rajoute le perso à la carte
                    carte.ajouterAffichable(m);
                    carte.ajouterAffichable(equipement); // on rajoute l'équipement à la carte en invisible

                }
            } else {
                Combattants c = combattant;
                Equipement equipement = (Equipement) contenu;

                // On vide la case de l'équipement
                carte.viderCase(choixX, choixY);

                // On déplace d'abord le personnage
                carte.getCase(x, y).retirerCombattant();
                c.setPosition(choixX, choixY);
                carte.ajouterAffichable(c);

                // on rajoute le perso à la carte
                carte.ajouterAffichable(c);
                carte.ajouterAffichable(equipement); // on rajoute l'équipement à la carte en invisible
            }
        }else {
            carte.getCase(x, y).retirerCombattant();
            combattant.setPosition(choixX, choixY);
            carte.ajouterAffichable(combattant);
            System.out.println(combattant.getNom() + " s'est déplacé en (" + choixX + ", " + choixY + ")");
        }
    }

    public void attaquer(Combattants attaquant, Combattants cible) {
        System.out.println("=== ATTAQUE ===");

        if (attaquant.getType().equals("p")) {
            Personnage p = (Personnage) attaquant;

            if (p.getArmeEquipee() == null) {
                System.out.println(p.getNom() + " n'a pas d'arme équipée et ne peut pas attaquer !");
                return;
            }

            int jetAttaque = random.nextInt(20) + 1; // 1d20
            int bonus = p.getArmeEquipee().estDistance() ? p.getDexterite() : p.getForce();
            int totalAttaque = jetAttaque + bonus;

            System.out.println(p.getNom() + " attaqye " + cible.getNom() + " avec " + p.getArmeEquipee().getNom());
            System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

            if (totalAttaque >= cible.getClasseArmure()) {
                int degats = p.getArmeEquipee().calculerDegats();
                cible.subirDegats(degats);
                System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degats + " PV.");
            }
            else {
                System.out.println(p.getNom() + " rate son attaque.");
            }
        }

        else {
            Monstre m = (Monstre) attaquant;

            int jetAttaque = random.nextInt(20) + 1;
            int bonus = (m.getPorteeAttaque() > 1) ? m.getDexterite() : m.getForce();
            int totalAttaque = jetAttaque + bonus;

            System.out.println(m.getNom() + " attaque " + cible.getNom());
            System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

            if (totalAttaque >= cible.getClasseArmure()) {
                int degats = m.getDegatsAttaque();
                cible.subirDegats(degats);
                System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degats + " PV.");
            } else {
                System.out.println(m.getNom() + " rate son attaque.");
            }

        }

    }

    public void ramasserEquipement(Personnage personnage, Equipement equipement) {
        if (equipement != null) {
            personnage.ajouterEquipement(equipement);
            System.out.println(personnage.getNom() + " a ramassé : " + equipement.getNom());
        }
        else {
            System.out.println("Aucun équipement à ramasser ici.");
        }
    }

    public void equiper(Personnage personnage) {
        System.out.println("Choisissez un équipement à équiper pour " + personnage.getNom() + ":");

        int index = 1;
        for (Equipement equipement : personnage.getEquipements()) {
            System.out.println(index + ": " + equipement);
            index++;
        }

        System.out.print("Quel equipement voulez vous equiper ? ");
        Scanner scanner = new Scanner(System.in);
        int choix = scanner.nextInt();

        if (choix < 1 || choix > personnage.getEquipements().size()) {
            System.out.println("Choix invalide.");
            return;
        }

        Equipement equipementChoisi = personnage.getEquipements().get(choix - 1);

        personnage.equiper(equipementChoisi);

        System.out.println(personnage.getNom() + " a équipé " + equipementChoisi + ".");
        System.out.println("Nouvelle vitesse : " + personnage.getVitesse());

    }

    public ArrayList<Combattants> getCombattants() {
        return combattants;
    }

    public Combattants getCombattantActuel() {
        return combattants.get(indexActuel);
    }

    public void passerAuProchainTour() {
        indexActuel = (indexActuel + 1) % combattants.size();
    }
}

