package affichage;

import donjon.*;

import java.util.Scanner;

public class AfficherObstacle {
    private final Scanner scanner;
    private final Donjon donjon;
    private final Carte carte;
    public AfficherObstacle(Scanner scanner, Donjon donjon, Carte carte){
        this.scanner = scanner;
        this.donjon = donjon;
        this.carte = carte;
    }

    public void affichePlacerObstacle() {
        while (true) {
            int h = demanderCoordonnée("hauteur", carte.getHauteur());
            int l = demanderCoordonnée("largeur", carte.getLargeur());
            if (!carte.placerObstacle(h, l)) {
                System.out.println("La case est déjà occupée, veuillez choisir une autre position.");
                continue;
            }
            System.out.print("Voulez-vous placer un autre obstacle ? (o/n) : ");
            String reponse = scanner.next().trim().toLowerCase();
            if (!reponse.equals("o")) break;
        }
    }

    private int demanderCoordonnée(String type, int max) {
        while (true) {
            try {
                System.out.println("Où souhaitez-vous placer l'obstacle sur la " + type + " (1 - " + max + ") ?");
                int valeur = scanner.nextInt() - 1;
                if (valeur >= 0 && valeur < max) {return valeur;}
                System.out.println("Veuillez entrer une " + type + " comprise entre 1 et " + max + ".");
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                scanner.nextLine();
            }
        }
    }
}
