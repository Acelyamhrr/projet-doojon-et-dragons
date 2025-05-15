package affichage;

import equipements.Equipement;
import personnages.*;
import donjon.*;

import java.util.ArrayList;
import java.util.Scanner;

public class    AffichagePersonnage {
    private final Scanner scanner;
    private final Donjon donjon;
    private final Carte carte;
    private static int numeroJoueur = 1;

    public AffichagePersonnage (Scanner scanner, Donjon donjon, Carte carte) {

        this.scanner = scanner;
        this.donjon = donjon;
        this.carte = carte;
    }

    public ArrayList<Personnage> afficher() {
        // choix du nom
        System.out.println("Chaque joueur doit créer son personnage.\n");
        ArrayList<Personnage> personnages = new ArrayList<>();

        Boolean continuer = true;
        while (continuer) {
            System.out.print("Joueur " + numeroJoueur + ", entrez votre nom/pseudo : ");
            String nom = scanner.next();
            scanner.nextLine();

            // choix de la race
            Race race = null;
            while (race == null) {
                System.out.print("\nChoisissez votre race parmi : \n1-Humain \n2-Nain \n3-Elfe \n4-Halfelin\n> ");
                int choix = scanner.nextInt();
                scanner.nextLine();
                switch (choix) {
                    case 1 -> race = Race.HUMAIN;
                    case 2 -> race = Race.NAIN;
                    case 3 -> race = Race.ELFE;
                    case 4 -> race = Race.HALFELIN;
                    default -> System.out.println("Choix invalide. Entrez un nombre entre 1 et 4 : ");
                }
            }

            // choix de la classe
            Personnage personnage = null;
            while (personnage == null) {
                System.out.print("\nChoisissez votre classe :\n1-Guerrier \n2-Clerc \n3-Magicien \n4-Roublard\n> ");
                int choix = scanner.nextInt();
                scanner.nextLine();
                switch (choix) {
                    case 1 -> personnage = new Guerrier(nom, race);
                    case 2 -> personnage = new Magicien(nom, race);
                    case 3 -> personnage = new Clerc(nom, race);
                    case 4 -> personnage = new Roublard(nom, race);
                    default -> System.out.println("Choix invalide. Réessayez : ");
                }
            }

            // choix des équipement a équiper
            System.out.println("\nChoisissez votre équipement de départ :");

            ArrayList<Equipement> equipements = personnage.getEquipements();
            ArrayList<Equipement> armes = new ArrayList<>();
            ArrayList<Equipement> armures = new ArrayList<>();

            for (Equipement e : equipements) {
                if (e.getTypeEquipement().equals("Arme")) {
                    armes.add(e);
                } else if (e.getTypeEquipement().equals("Armure")) {
                    armures.add(e);
                }
            }

            // Choix de l'arme
            if (!armes.isEmpty()) {
                System.out.println("\nArmes disponibles :");
                for (int i = 0; i < armes.size(); i++) {
                    System.out.println((i + 1) + ". " + armes.get(i));
                }
                System.out.print("Quelle arme souhaitez-vous équiper ? (numéro) : ");
                int choixArme = scanner.nextInt() - 1;
                scanner.nextLine();

                if (choixArme >= 0 && choixArme < armes.size()) {
                    personnage.equiper(armes.get(choixArme));
                    System.out.println("Arme équipée : " + armes.get(choixArme).getNom());
                } else {
                    System.out.println("Aucune arme équipée.");
                }
            } else {
                System.out.println("Aucune arme disponible.");
            }

            // Choix de l'armure
            if (!armures.isEmpty()) {
                System.out.println("\nArmures disponibles :");
                for (int i = 0; i < armures.size(); i++) {
                    System.out.println((i + 1) + ". " + armures.get(i));
                }
                System.out.print("Quelle armure souhaitez-vous équiper ? (numéro) : ");
                int choixArmure = scanner.nextInt() - 1;
                scanner.nextLine();

                if (choixArmure >= 0 && choixArmure < armures.size()) {
                    personnage.equiper((equipements.Armure) armures.get(choixArmure));
                    System.out.println("Armure équipée : " + armures.get(choixArmure).getNom());
                } else {
                    System.out.println("Aucune armure équipée.");
                }
            } else {
                System.out.println("Aucune armure disponible.");
            }




            // ajt personnage a la liste
            personnages.add(personnage);

            // affichage du personnage
            System.out.println("\nPersonnage créé avec succès !");
            System.out.println("\n" + personnage);

            numeroJoueur++;

            // continuer ?
            System.out.print("Creér un autre personnage ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            System.out.println("Valeur de continuer avant boucle : " + continuer);
            System.out.println();
        }
        return personnages;
    }

    public void afficherPlacerPersonnage(Personnage p) {
        int x, y;
        boolean placeTrouvee = false;

        while (!placeTrouvee) {
            System.out.println("Ou souhaité vous placer le personnage \"" + p.getNom() + "\" ?");
            System.out.print("  Ligne 0 à " + carte.getHauteur() + " : ");
            x = scanner.nextInt() - 1;
            System.out.print("  Colonne 0 à " + carte.getLargeur() + " : ");
            y = scanner.nextInt() - 1;

            // vérifié que c'est dans les limite de la carte
            if (carte.dansLimites(x, y))  {

                // vérifie si la case est libre
                if (donjon.getCarte().getCase(x, y).estLibre()) {
                    p.setPosition(x, y);
                    p.getAffichage();

                    // Ajout du personnage a la carte et à la liste
                    if (donjon.ajouterEntite(p)) {
                        System.out.println("Personnage \"" + p.getNom() + "\" placé à (" + x + ", " + y + ").");
                        placeTrouvee = true;
                    } else {
                        System.out.println("Erreur : impossible d'ajouter ce personnage à la carte.");
                    }
                } else {
                    System.out.println("Cette case est déjà occupé, veuillez en choisir une autre");
                }
            } else {
                System.out.println("Les coordonées sont en dehors de la carte veuillez réessayer");
            }
        }
    }
}
