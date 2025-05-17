package affichage;

import donjon.Carte;
import donjon.Donjon;
import monstres.Dragon;
import monstres.Gobelin;
import monstres.Monstre;


import java.util.ArrayList;
import java.util.Scanner;

public class AffichageMonstre {
    private final Scanner scanner;
    private final Donjon donjon;
    private final Carte carte;

    public AffichageMonstre(Scanner scanner, Donjon donjon, Carte carte) {
        this.scanner = scanner;
        this.donjon = donjon;
        this.carte = carte;
    }

    // Configuration des monstres pour le maitre du jeux
    public ArrayList<Monstre> creerMonstres() {
        ArrayList<Monstre> monstres = new ArrayList<>();
        boolean continuer = true;

        System.out.println("********************************************************************************\nConfiguration des monstres\n********************************************************************************");
        while (continuer) {
            String nom = "";
            boolean saisieValidee = false;
            int choix = 0;
            do {
                try {
                    System.out.print("Entrez l'espèce du monstre \n1) Dragon \n2) Gobelin \n3) customiser votre monstre \n4) Afficher les fiches de Dragon et Gobelin => ");
                    choix = scanner.nextInt();
                    scanner.nextLine();
                    if (choix < 1 || choix > 4) {
                        System.out.println("Veuillez entrer un nombre entre 1 et 3");
                    } else {
                        saisieValidee = true;
                    }
                } catch (Exception e) {
                    System.out.println("Veuillez entrer un nombre valide (1/2/3)");
                    scanner.nextLine();
                }
            } while (!saisieValidee);
            saisieValidee = false;
            do{
                try{
                    switch (choix) {
                        case 1 -> {monstres.add(ajouterDragon());}
                        case 2 -> {monstres.add(ajouterGobelin());}
                        case 3 -> { monstres.add(ajouterNouveauMonstre());}
                        case 4 -> {afficherMenuMonstre();}
                    }
                    saisieValidee = true;
                }catch (Exception e){
                    System.out.println("Erreur : Veuillez entrer un nombre valide");
                }
            }while(!saisieValidee);
            System.out.print("Créer un autre monstre ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            System.out.println();
        }
         return monstres;
    }

    public void afficherPlacerMonstres(Monstre m) {
        int x, y;
        boolean placeTrouvee = false;

        while (!placeTrouvee) {
            System.out.println("Ou souhaité vous placer le monstre\"" + m.getNom() + "\" ?");
            System.out.print("  Ligne 0 à " + carte.getHauteur() + " : ");
            x = scanner.nextInt() - 1;
            System.out.print("  Colonne 0 à " + carte.getLargeur() + " : ");
            y = scanner.nextInt() - 1;

            // vérifié que c'est dans les limite de la carte
            if (carte.dansLimites(x, y))  {

                // vérifie si la case est libre
                if (donjon.getCarte().getCase(x, y).estLibre()) {
                    m.setPosition(x, y);
                    m.getAffichage();

                    // Ajout du monstre a la carte et à la liste
                    if (donjon.ajouterEntite(m)) {
                        System.out.println("Monstre \"" + m.getNom() + "\" placé à (" + x + ", " + y + ").");
                        placeTrouvee = true;
                    } else {
                        System.out.println("Erreur : impossible d'ajouter ce monstre à la carte.");
                    }
                }else{
                    System.out.println("Cette case est déjà occupé, veuillez en choisir une autre");
                }
            }else{
                System.out.println("Les coordonnées sont en dehors de la carte veuillez réessayer");
            }
        }
    }

    private Monstre ajouterDragon(){
        Monstre monstre;
        String nom;
        System.out.println("veuillez entrer le nom du Dragon");
        nom = scanner.next();
        scanner.nextLine();
        monstre = new Dragon(nom);
        return monstre;
    }

    private Monstre ajouterGobelin(){
        Monstre monstre;
        String nom;
        System.out.println("veuillez entrer le nom du Gobelin");
        nom = scanner.next();
        scanner.nextLine();
        monstre = new Gobelin(nom);
        return monstre;
    }

    private Monstre ajouterNouveauMonstre(){
        Monstre monstre = null;
        String nom;
        boolean saisieValidee = false;
        while(!saisieValidee){
            try{
                System.out.println("veuillez entrer le nom du monstre");
                            nom = scanner.next();
                            scanner.nextLine();
                            System.out.print("Points de vie : ");
                            int pointsDeVie = scanner.nextInt();
                            System.out.print("Vitesse : ");
                            int vitesse = scanner.nextInt();
                            System.out.print("Force : ");
                            int force = scanner.nextInt();
                            System.out.print("Dextérité : ");
                            int dexterite = scanner.nextInt();
                            System.out.print("Classe d'armure : ");
                            int classeArmure = scanner.nextInt();
                            System.out.print("Initiative : ");
                            int initiative = scanner.nextInt();
                            System.out.print("Portée de l'attaque : ");
                            int porteeAttaque = scanner.nextInt();
                            System.out.print("Dégâts de l'attaque : ");
                            int degatsAttaque = scanner.nextInt();
                            scanner.nextLine(); // Consommer le retour de ligne
                            monstre = new Monstre(nom, "Monstre", porteeAttaque, degatsAttaque, pointsDeVie, vitesse, force, dexterite, classeArmure, initiative);
            }catch (Exception e){
                System.out.println("Veuillez entrer une valeur valide");
            }
            saisieValidee = true;
        }
        return monstre;
    }

    public void afficherMenuMonstre() {
        System.out.println("Tapez 'x' pour afficher les caractéristiques d'un Dragon et d'un Gobelin.");
        String rep = scanner.next();
        scanner.nextLine();

        if (rep.equals("x")) {
            Dragon dragon = new Dragon("Dragon");
            Gobelin gobelin = new Gobelin("Gobelin");
            afficherFiche(dragon);
            afficherFiche(gobelin);
        }
    }

    private void afficherFiche(Monstre monstre) {
        String nom = monstre.getNom();
        int pv = monstre.getPointsDeVie();
        int attaque = monstre.getDegatsAttaque();
        int portee = monstre.getPorteeAttaque();
        int defense = monstre.getDexterite();
        int vitesse = monstre.getVitesse();
        int force = monstre.getForce();;
        int classe = monstre.getClasseArmure();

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
