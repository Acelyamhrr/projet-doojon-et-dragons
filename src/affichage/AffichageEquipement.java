package affichage;

import jeu.carte.Carte;
import jeu.Donjon;
import affichable.equipements.Arme;
import affichable.equipements.Armure;

import java.util.Scanner;

public class AffichageEquipement {
    private final Scanner m_scanner;
    private final Donjon m_donjon;
    private final Carte m_carte;

    public AffichageEquipement(Scanner scanner, Donjon donjon, Carte carte) {
        this.m_scanner = scanner;
        this.m_donjon = donjon;
        this.m_carte = carte;
    }

    public void afficherPlacerArme() {
        int h, l = 0;
        boolean continuer = true;
        Arme armeChoisie = null;

        while (continuer) {
            boolean positionValide = false;
            armeChoisie = choisirArme();

            while (!positionValide) {
                try {
                    System.out.println("À quelle hauteur placer l'arme ? (1 à " + m_carte.getHauteur() + ")");
                    h = m_scanner.nextInt() - 1;
                    System.out.println("À quelle largeur placer l'arme ? (1 à " + m_carte.getLargeur() + ")");
                    l = m_scanner.nextInt() - 1;
                    m_scanner.nextLine(); // nettoyer la ligne
                    if (m_carte.dansLimites(l, h)) {
                        armeChoisie.setPosition(h, l);
                        if (m_donjon.ajouterEntite(armeChoisie)) {
                            positionValide = true;
                        } else {
                            System.out.println("Erreur : cette case est déjà occupée.");
                        }
                    } else {
                        System.out.println("Veuillez entrer des points qui sont sur la carte.");
                    }
                } catch (Exception e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                    m_scanner.nextLine();
                }
            }
            System.out.print("Voulez-vous placer une autre arme ? (o/n) ");
            String reponse = m_scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
        }
    }

    public void afficherPlacerArmure() {
        int h, l = 0;
        boolean continuer = true;
        Armure armureChoisie;

        while (continuer) {
            boolean positionValide = false;
            armureChoisie = choisirArmure();

            while (!positionValide) {
                try {
                    System.out.println("À quelle hauteur placer l'armure ? (1 à " + m_carte.getHauteur() + ")");
                    h = m_scanner.nextInt() - 1;
                    System.out.println("À quelle largeur placer l'armure ? (1 à " + m_carte.getLargeur() + ")");
                    l = m_scanner.nextInt() - 1;
                    m_scanner.nextLine(); // nettoyer la ligne

                    if (m_carte.dansLimites(l, h)) {
                        armureChoisie.setPosition(h, l);
                        if (m_donjon.ajouterEntite(armureChoisie)) {
                            positionValide = true;
                        } else {
                            System.out.println("Erreur : cette case est déjà occupée.");
                        }
                    } else {
                        System.out.println("Veuillez entrer des points qui sont sur la carte.");
                    }
                } catch (Exception e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                    m_scanner.nextLine();
                }
            }
            System.out.print("Voulez-vous placer une autre armure ? (o/n) ");
            String reponse = m_scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
        }
    }

    private Arme choisirArme() {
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
             System.out.println("8) épée à deux mains");
            System.out.print("=> ");
            try {
                choix = m_scanner.nextInt();
                m_scanner.nextLine();
                switch (choix) {
                    case 1 -> armeChoisie = new Arme("bâton");
                    case 2 -> armeChoisie = new Arme("masse d'armes");
                    case 3 -> armeChoisie = new Arme("épée longue");
                    case 4 -> armeChoisie = new Arme("rapière");
                    case 5 -> armeChoisie = new Arme("arbalète légère");
                    case 6 -> armeChoisie = new Arme("fronde");
                    case 7 -> armeChoisie = new Arme("arc court");
                    case 8-> armeChoisie = new Arme("épée à deux mains");
                    default -> System.out.println("Choix invalide, veuillez réessayer.");
                }
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                m_scanner.nextLine(); // vider sinon boucle infinie
            }
        }
        return armeChoisie;
    }

    private Armure choisirArmure() {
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
                choix = m_scanner.nextInt();
                switch (choix) {
                    case 1 -> armureChoisie = new Armure("armure d'écailles");
                    case 2 -> armureChoisie = new Armure("demi-plate");
                    case 3 -> armureChoisie = new Armure("cotte de mailles");
                    case 4 -> armureChoisie = new Armure("harnois");
                    default -> System.out.println("Choix invalide, veuillez réessayer.");
                }
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                m_scanner.nextLine();
            }
        }
        return armureChoisie;
    }
}
