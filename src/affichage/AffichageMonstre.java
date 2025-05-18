package affichage;

import jeu.carte.Carte;
import jeu.Donjon;
import affichable.combattants.monstres.Dragon;
import affichable.combattants.monstres.Gobelin;
import affichable.combattants.monstres.Monstre;

import java.util.ArrayList;
import java.util.Scanner;

public class AffichageMonstre {
    private final Scanner m_scanner;
    private final Donjon m_donjon;
    private final Carte m_carte;

    public AffichageMonstre(Scanner scanner, Donjon donjon, Carte carte) {
        this.m_scanner = scanner;
        this.m_donjon = donjon;
        this.m_carte = carte;
    }

    // Configuration des monstres pour le maître du jeu
    public ArrayList<Monstre> creerMonstres() {
        ArrayList<Monstre> monstres = new ArrayList<>();
        boolean continuer = true;

        System.out.println("********************************************************************************\nConfiguration des monstres\n********************************************************************************");
        while (continuer) {
            boolean saisieValidee = false;
            int choix = 0;
            do {
                try {
                    System.out.print("Entrez l'espèce du monstre \n1) Dragon \n2) Gobelin \n3) Customiser votre monstre \n4) Afficher les fiches de Dragon et Gobelin => ");
                    choix = m_scanner.nextInt();
                    m_scanner.nextLine();
                    if (choix < 1 || choix > 4) {
                        System.out.println("Veuillez entrer un nombre entre 1 et 4");
                    } else {
                        saisieValidee = true;
                    }
                } catch (Exception e) {
                    System.out.println("Veuillez entrer un nombre valide (1/2/3/4)");
                    m_scanner.nextLine();
                }
            } while (!saisieValidee);

            saisieValidee = false;
            do {
                try {
                    switch (choix) {
                        case 1 -> monstres.add(ajouterDragon());
                        case 2 -> monstres.add(ajouterGobelin());
                        case 3 -> monstres.add(ajouterNouveauMonstre());
                        case 4 -> afficherMenuMonstre();
                    }
                    saisieValidee = true;
                } catch (Exception e) {
                    System.out.println("Erreur : Veuillez entrer un nombre valide");
                }
            } while (!saisieValidee);

            System.out.print("Créer un autre monstre ? (o/n) : ");
            String reponse = m_scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            System.out.println();
        }
        return monstres;
    }

    public void afficherPlacerMonstres(Monstre m) {
        int x, y;
        boolean placeTrouvee = false;

        while (!placeTrouvee) {
            System.out.println("Où souhaitez-vous placer le monstre \"" + m.getNom() + "\" ?");
            System.out.print("  Ligne 0 à " + m_carte.getHauteur() + " : ");
            x = m_scanner.nextInt() - 1;
            System.out.print("  Colonne 0 à " + m_carte.getLargeur() + " : ");
            y = m_scanner.nextInt() - 1;

            // Vérifie que c'est dans les limites de la carte
            if (m_carte.dansLimites(x, y)) {

                // Vérifie si la case est libre
                if (m_donjon.getCarte().getCase(x, y).estLibre()) {
                    m.setPosition(x, y);
                    m.getAffichage();

                    // Ajout du monstre à la carte et à la liste
                    if (m_donjon.ajouterEntite(m)) {
                        System.out.println("Monstre \"" + m.getNom() + "\" placé à (" + x + ", " + y + ").");
                        placeTrouvee = true;
                    } else {
                        System.out.println("Erreur : impossible d'ajouter ce monstre à la carte.");
                    }
                } else {
                    System.out.println("Cette case est déjà occupée, veuillez en choisir une autre.");
                }
            } else {
                System.out.println("Les coordonnées sont en dehors de la carte, veuillez réessayer.");
            }
        }
    }

    private Monstre ajouterDragon() {
        Monstre monstre;
        String nom;
        System.out.println("Veuillez entrer le nom du Dragon : ");
        nom = m_scanner.next();
        m_scanner.nextLine();
        monstre = new Dragon(nom);
        return monstre;
    }

    private Monstre ajouterGobelin() {
        Monstre monstre;
        String nom;
        System.out.println("Veuillez entrer le nom du Gobelin : ");
        nom = m_scanner.next();
        m_scanner.nextLine();
        monstre = new Gobelin(nom);
        return monstre;
    }

    private Monstre ajouterNouveauMonstre() {
        Monstre monstre = null;
        String nom;
        boolean saisieValidee = false;
        while (!saisieValidee) {
            try {
                System.out.println("Veuillez entrer le nom du monstre : ");
                nom = m_scanner.next();
                m_scanner.nextLine();
                System.out.print("Points de vie         : ");
                int pointsDeVie = m_scanner.nextInt();
                System.out.print("Vitesse               : ");
                int vitesse = m_scanner.nextInt();
                System.out.print("Force                 : ");
                int force = m_scanner.nextInt();
                System.out.print("Dextérité             : ");
                int dexterite = m_scanner.nextInt();
                System.out.print("Classe d'armure       : ");
                int classeArmure = m_scanner.nextInt();
                System.out.print("Initiative            : ");
                int initiative = m_scanner.nextInt();
                System.out.print("Portée de l'attaque   : ");
                int porteeAttaque = m_scanner.nextInt();
                System.out.print("Dégâts de l'attaque   : ");
                int degatsAttaque = m_scanner.nextInt();
                m_scanner.nextLine(); // Consommer le retour de ligne
                monstre = new Monstre(nom, "Monstre", porteeAttaque, degatsAttaque, pointsDeVie, vitesse, force, dexterite, classeArmure, initiative);
                saisieValidee = true;
            } catch (Exception e) {
                System.out.println("Veuillez entrer une valeur valide.");
                m_scanner.nextLine();
            }
        }
        return monstre;
    }

    public void afficherMenuMonstre() {
        System.out.println("Tapez 'x' pour afficher les caractéristiques d’un Dragon et d’un Gobelin.");
        String rep = m_scanner.next();
        m_scanner.nextLine();

        if (rep.equals("x")) {
            Dragon dragon = new Dragon("Dragon");
            Gobelin gobelin = new Gobelin("Gobelin");
            afficherFiche(dragon);
            afficherFiche(gobelin);
        }
    }

    private void afficherFiche(Monstre monstre) {
        String nom = monstre.getNom();
        int pv = monstre.getM_pointsDeVie();
        int attaque = monstre.getM_degatsAttaque();
        int portee = monstre.getM_porteeAttaque();
        int defense = monstre.getM_dexterite();
        int vitesse = monstre.getM_vitesse();
        int force = monstre.getM_force();
        int classe = monstre.getM_classeArmure();

        String encadre =
                        "+---------------------------+\n" +
                        String.format("| %-25s |\n", nom.toUpperCase()) +
                        "+---------------------------+\n" +
                        String.format("| PV       : %-13d |\n", pv) +       // chaine dont la longueur totale est de 12
                        String.format("| Attaque  : %-13d |\n", attaque) +
                        String.format("| Portée   : %-13d |\n", portee) +
                        String.format("| Défense  : %-13d |\n", defense) +
                        String.format("| Vitesse  : %-13s |\n", vitesse) +
                        String.format("| Force    : %-13s |\n", force) +
                        String.format("| Classe   : %-13s |\n", classe) +

                        "+---------------------------+\n";

        System.out.println(encadre);
    }
}
