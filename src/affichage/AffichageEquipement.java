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
        int h,l = 0;
        boolean continuer = true;
        Arme armeChoisie = null;

       while (continuer) {
           boolean positionValide = false;
           armeChoisie = choisirArme();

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
        int h,l = 0;
        boolean continuer = true;
        Armure armureChoisie;

        while (continuer) {
            boolean positionValide = false;
            armureChoisie = choisirArmure();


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

    private Arme choisirArme(){
        Arme armeChoisie = null;
        int choix;

        while (armeChoisie == null) {
            System.out.println("Veuillez choisir l'arme que vous voulez placer :");
            System.out.println("1) bâton");
            System.out.println("2) masse d'armes");
            System.out.println("3) épée longue");
            System.out.println("4) rapière");
            System.out.println("5) arbalète légère");
            System.out.println("6) fronde");
            System.out.println("7) arc court");
            System.out.print("=> ");
            try {
                choix = scanner.nextInt();
                scanner.nextLine();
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
                scanner.nextLine(); // vider sinon boucle infinie
            }
        }
        return armeChoisie;
    }

    private Armure choisirArmure(){
        Armure armureChoisie = null;
        int choix;

        while (armureChoisie == null) {
            System.out.println("Veuillez choisir l'armure que vous voulez placer :");
            System.out.println("1) armure d'écailles");
            System.out.println("2) demi-plate");
            System.out.println("3) cotte de mailles");
            System.out.println("4) harnois");
            System.out.print("Votre choix : ");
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
        return armureChoisie;
    }
}
