package affichage;

import donjon.Carte;
import donjon.Donjon;
import equipements.Arme;

import java.util.Scanner;

public class AffichageEquipement {
    private final Scanner scanner;
    private final Donjon donjon;
    private final Carte carte;

    public AffichageEquipement(Scanner scanner, Donjon donjon, Carte carte) {
        this.scanner = scanner;
        this.donjon = donjon;
        this.carte = carte;
    }

    public void afficherPlacerArme() {
        int h = 0;
        int l = 0;
        boolean continuer = true;
        Arme armeChoisie = null;

        while (continuer) {
            System.out.print("Veuillez choisir l'arme que vous voulez placer :  \n1) bâton \n2) masse d'armes \n" +
                    "3) épée longue \n 4) rapière \n 5) arbalète légère \n 6) fronde \n 7) arc court :  " );
            int choix = scanner.nextInt();

            switch (choix) {
                case 1 -> armeChoisie = new Arme("bâton");
                case 2 -> armeChoisie = new Arme("masse d'armes");
                case 3 -> armeChoisie = new Arme("épée longue");
                case 4 -> armeChoisie = new Arme("rapière");
                case 5 -> armeChoisie = new Arme("arbalète légère");
                case 6 -> armeChoisie = new Arme("fronde");
                case 7 -> armeChoisie = new Arme("arc court");
                default -> continuer = false;
            }
            continuer = false;
        }

        boolean positionValide = false;
        while (!positionValide) {
            try {
                System.out.println("À quelle hauteur placer l'arme ? (1 à " + carte.getHauteur() + ")");
                h = scanner.nextInt() - 1;

                System.out.println("À quelle largeur placer l'arme ? (1 à " + carte.getLargeur() + ")");
                l = scanner.nextInt() - 1;
                scanner.nextLine(); // nettoyer la ligne

                if (carte.dansLimites(l, h)) {
                    armeChoisie.setPosition(h, l);
                    if(donjon.ajouterEntite(armeChoisie)) {
                        positionValide = true;
                    }else {
                        System.out.println("Erreur : impossible d'ajouter cette arme sur la carte");
                    }
                }

            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                scanner.nextLine();
            }
        }

    }
}
