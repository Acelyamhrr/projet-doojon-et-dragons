package affichage;

import donjon.Carte;
import donjon.Donjon;
import equipements.Arme;
import equipements.Armure;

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
        int choix;
        boolean continuer = true;
        Arme armeChoisie = null;

       while (continuer) {
           while (armeChoisie == null) {
               System.out.print("""
                Veuillez choisir l'arme que vous voulez placer :
                1) bâton
                2) masse d'armes
                3) épée longue
                4) rapière
                5) arbalète légère
                6) fronde
                7) arc court
                Votre choix : """);
               try {
                   choix = scanner.nextInt();

                   switch (choix) {
                       case 1 -> armeChoisie = new Arme("bâton");
                       case 2 -> armeChoisie = new Arme("masse d'armes");
                       case 3 -> armeChoisie = new Arme("épée longue");
                       case 4 -> armeChoisie = new Arme("rapière");
                       case 5 -> armeChoisie = new Arme("arbalète légère");
                       case 6 -> armeChoisie = new Arme("fronde");
                       case 7 -> armeChoisie = new Arme("arc court");
                       default -> System.out.println("Choix invalide, veuillez réessayer.");
                   }
               } catch (Exception e) {
                   System.out.println("Veuillez entrer un nombre valide.");
                   scanner.nextLine();
               }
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
                           System.out.println("Erreur : cette case est déjà occupé");
                       }
                   }else{
                       System.out.println("Veuillez entrer des points qui sont sur la carte");
                   }
               } catch (Exception e) {
                   System.out.println("Veuillez entrer un nombre valide.");
                   scanner.nextLine();
               }
           }
           System.out.print("Voulez-vous placer une autre arme ? (o/n) ");
           String reponse = scanner.nextLine().trim().toLowerCase();
           continuer = reponse.equals("o");
       }

    }

    public void afficherPlacerArmure(){
        int h = 0;
        int l = 0;
        int choix;
        boolean continuer = true;
        Armure armureChoisie = null;

        while (continuer) {
            while (armureChoisie == null) {
                System.out.print("""
                Veuillez choisir l'armure que vous voulez placer :
                1) armure d'écailles
                2) demi-plate
                3) cotte de mailles
                4) harnois
                Votre choix : """);
                try {
                    choix = scanner.nextInt();

                    switch (choix) {
                        case 1 -> armureChoisie = new Armure("armure d'écailles");
                        case 2 -> armureChoisie = new Armure("demi-plate");
                        case 3 -> armureChoisie = new Armure("cotte de mailles");
                        case 4 -> armureChoisie = new Armure("harnois");
                        default -> System.out.println("Choix invalide, veuillez réessayer.");
                    }
                } catch (Exception e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                    scanner.nextLine();
                }
            }

            boolean positionValide = false;
            while (!positionValide) {
                try {
                    System.out.println("À quelle hauteur placer l'armure ? (1 à " + carte.getHauteur() + ")");
                    h = scanner.nextInt() - 1;

                    System.out.println("À quelle largeur placer l'armure ? (1 à " + carte.getLargeur() + ")");
                    l = scanner.nextInt() - 1;
                    scanner.nextLine(); // nettoyer la ligne

                    if (carte.dansLimites(l, h)) {
                        armureChoisie.setPosition(h, l);
                        if(donjon.ajouterEntite(armureChoisie)) {
                            positionValide = true;
                        }else {
                            System.out.println("Erreur : cette case est déjà occupé");
                        }
                    }else{
                        System.out.println("Veuillez entrer des points qui sont sur la carte");
                    }
                } catch (Exception e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                    scanner.nextLine();
                }
            }
            System.out.print("Voulez-vous placer une autre armure ? (o/n) ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
        }
    }
}
