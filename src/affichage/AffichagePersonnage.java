package affichage;

import personnages.*;

import java.util.ArrayList;
import java.util.Scanner;

public class AffichagePersonnage {
    private final Scanner scanner;
    private static int numeroJoueur = 1;

    public AffichagePersonnage (Scanner scanner) {
        this.scanner = scanner;
    }

    public ArrayList<Personnage> afficher() {
        // choix du nom
        System.out.println("Chaque joueur doit créer son personnage.\n");
        ArrayList<Personnage> personnages = new ArrayList<>();

        Boolean continuer = true;
        while (continuer) {
            System.out.println("Joueur " + numeroJoueur + ", entrez votre nom/pseudo : ");
            String nom = scanner.nextLine();

            // choix de la race
            Race race = null;
            while (race == null) {
                System.out.println("\nChoisissez votre race parmi : \n1-Humain \n2-Nain \n3-Elfe \n4-Halfelin\n>");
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
                System.out.println("\nChoisissez votre classe :\n1-Guerrier \n2-Clerc \n3-Magicien \n4-Roublard\n>");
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

            // ajt personnage a la liste
            personnages.add(personnage);

            // affichage du personnage
            System.out.println("\nPersonnage créé avec succès !");
            System.out.println("\n" + personnage);

            numeroJoueur++;

            // continuer ?
            System.out.println("Creér un autre personnage ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            System.out.println("Valeur de continuer avant boucle : " + continuer);
            System.out.println();
        }
        return personnages;
    }
}
