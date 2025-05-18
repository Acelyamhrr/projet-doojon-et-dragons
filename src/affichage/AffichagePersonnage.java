package affichage;

import affichable.combattants.personnages.*;
import affichable.equipements.Armure;
import affichable.equipements.Equipement;
import jeu.Donjon;
import jeu.carte.Carte;
import personnages.*;

import java.util.ArrayList;
import java.util.Scanner;

public class AffichagePersonnage {
    private final Scanner m_scanner;
    private final Donjon m_donjon;
    private final Carte m_carte;
    private static int m_numeroJoueur = 1;

    public AffichagePersonnage (Scanner scanner, Donjon donjon, Carte carte) {
        this.m_scanner = scanner;
        this.m_donjon = donjon;
        this.m_carte = carte;
    }

    public ArrayList<Personnage> afficher() {
        Race race = null;
        Personnage personnage = null;
        ArrayList<Personnage> personnages = new ArrayList<>();
        ArrayList<Equipement> armes = new ArrayList<>();
        ArrayList<Equipement> armures = new ArrayList<>();
        Boolean continuer = true;

        System.out.println("Chaque joueur doit créer son personnage.\n");
        while (continuer) {

            System.out.print("Joueur " + m_numeroJoueur + ", entrez votre nom/pseudo : "); // choix du nom
            String nom = m_scanner.next();
            m_scanner.nextLine();

            race = choisirRace();   // choix de la race
            personnage = choisirClasse(nom, race); //   // choix de la classe

            ArrayList<Equipement> equipements = personnage.getEquipements(); // déclaration de la liste
            // Ajout des équipements à la liste
            for (Equipement e : equipements) {
                if (e.getTypeEquipement().equals("Arme")) {
                    armes.add(e);
                } else if (e.getTypeEquipement().equals("Armure")) {
                    armures.add(e);
                }
            }
            while (true) {
                try {
                    System.out.println("\nChoisissez votre équipement de départ :");
                    choisirEtEquiperArme(personnage, armes, m_scanner);
                    choisirEtEquiperArmure(personnage, armures, m_scanner);
                    break; // sort de la boucle si tt est bon
                } catch (Exception e) {
                    System.out.println("Veuillez réessayer avec des valeurs valides.");
                    m_scanner.nextLine();
                }
            }
            personnages.add(personnage);
            // affichage du personnage
            System.out.println("\nPersonnage créé avec succès !");
            System.out.println("\n" + personnage);
            m_numeroJoueur++;
            // continuer ?
            System.out.print("Creér un autre personnage ? (o/n) : ");
            String reponse = m_scanner.nextLine().trim().toLowerCase();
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
            System.out.print("  Ligne 0 à " + m_carte.getHauteur() + " : ");
            x = m_scanner.nextInt() - 1;
            System.out.print("  Colonne 0 à " + m_carte.getLargeur() + " : ");
            y = m_scanner.nextInt() - 1;

            // vérifié que c'est dans les limite de la carte
            if (m_carte.dansLimites(x, y))  {

                // vérifie si la case est libre
                if (m_donjon.getCarte().getCase(x, y).estLibre()) {
                    p.setPosition(x, y);
                    p.getAffichage();

                    // Ajout du personnage a la carte et à la liste
                    if (m_donjon.ajouterEntite(p)) {
                        System.out.println("Personnage \"" + p.getNom() + "\" placé à (" + (x+1) + ", " + (y+1) + ").");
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

   private Race choisirRace() {
        Race race = null;
        while (race == null) {
            try {
                System.out.println("\nChoisissez votre race parmi :");
                System.out.println("1 - Humain");
                System.out.println("2 - Nain");
                System.out.println("3 - Elfe");
                System.out.println("4 - Halfelin");
                System.out.print("=> ");

                int choix = m_scanner.nextInt();
                m_scanner.nextLine();

                switch (choix) {
                    case 1 -> race = Race.HUMAIN;
                    case 2 -> race = Race.NAIN;
                    case 3 -> race = Race.ELFE;
                    case 4 -> race = Race.HALFELIN;
                    default -> System.out.println("Veuillez entrer un nombre entre 1 et 4.");
                }
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                m_scanner.nextLine();
            }
        }
        return race;
    }

    private Personnage choisirClasse(String nom, Race race){
        Personnage personnage = null;
        while (personnage == null) {
            try {
                System.out.println("\nChoisissez votre classe :");
                System.out.println("1 - Guerrier");
                System.out.println("2 - Clerc");
                System.out.println("3 - Magicien");
                System.out.println("4 - Roublard");
                System.out.print("> ");
                int choix = m_scanner.nextInt();
                m_scanner.nextLine();

                switch (choix) {
                    case 1 -> personnage = new Guerrier(nom, race);
                    case 2 -> personnage = new Magicien(nom, race);
                    case 3 -> personnage = new Clerc(nom, race);
                    case 4 -> personnage = new Roublard(nom, race);
                    default -> System.out.println("Veuillez entrer un nombre entre 1 et 4. ");
                }
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                m_scanner.nextLine();
            }
        }
        return personnage;
    }

    private void choisirEtEquiperArme(Personnage personnage, ArrayList<Equipement> armes, Scanner scanner) {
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
    }

    private void choisirEtEquiperArmure(Personnage personnage, ArrayList<Equipement> armures, Scanner scanner) {
        if (!armures.isEmpty()) {
            System.out.println("\nArmures disponibles :");
            for (int i = 0; i < armures.size(); i++) {
                System.out.println((i + 1) + ". " + armures.get(i));
            }
            System.out.print("Quelle armure souhaitez-vous équiper ? (numéro) : ");
            int choixArmure = scanner.nextInt() - 1;
            scanner.nextLine();
            if (choixArmure >= 0 && choixArmure < armures.size()) {
                personnage.equiper((Armure) armures.get(choixArmure));
                System.out.println("Armure équipée : " + armures.get(choixArmure).getNom());
            } else {
                System.out.println("Aucune armure équipée.");
            }
        } else {
            System.out.println("Aucune armure disponible.");
        }
    }


}
