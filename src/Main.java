import affichage.AffichageCarte;
import affichage.AffichageMonstre;
import personnages.*;

import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        System.out.println("Bienvenue dans DOOnjon et Dragons");

        Scanner scanner = new Scanner(System.in);

        // choix du nom
        System.out.println("Entrez le nom de votre personnage : ");
        String nom = scanner.nextLine();

        // choix de la race
        System.out.println("\nChoisissez une race : \n1-Humain \n2-Nain \n3-Elfe \n4-Halfelin\n>");

        Race race = null;
        while (race == null) {
            int choix = scanner.nextInt();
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
            System.out.println("\nChoisissez une classe :\n1-Guerrier \n2-Clerc \n3-Magicien \n4-Roublard\n>");
            int choix = scanner.nextInt();
            System.out.println("\n");

            switch (choix) {
                case 1 -> personnage = new Guerrier(nom, race);
                case 2 -> personnage = new Magicien(nom, race);
                case 3 -> personnage = new Clerc(nom, race);
                case 4 -> personnage = new Roublard(nom, race);
                default -> System.out.println("Choix invalide. Réessayez : ");
            }
        }

        // affichage du personnage
        System.out.println("\nPersonnage créé avec succès !");
        System.out.println("\n" + personnage);
        scanner.close();

        AffichageMonstre affichageMonstre = new AffichageMonstre("Dragon");
        AffichageCarte affichage = new AffichageCarte();
        affichage.afficherMap();
    }


    // Le Maître du Jeu configure les monstres

}