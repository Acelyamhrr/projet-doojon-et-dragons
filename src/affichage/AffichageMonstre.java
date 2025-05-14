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
        System.out.println("********************************************************************************\nConfiguration des monstres\n********************************************************************************");
        ArrayList<Monstre> monstres = new ArrayList<>();

        boolean continuer = true;
        Monstre monstre;

        while (continuer) {
            String nom = "";
            System.out.print("Entrez l'espèce du monstre \n1) Dragon \n2) Gobelin \n3) customiser votre monstre \n => ");
            int choix = scanner.nextInt();
            boolean saisieValidee = false;
            do{
                try{

                    switch (choix) {
                        case 1 -> {
                            System.out.println("veuillez entrer le nom du dragon");
                            nom = scanner.next();
                            scanner.nextLine();
                            monstre = new Dragon(nom);
                            monstres.add(monstre);
                        }
                        case 2 -> {
                            System.out.println("veuillez entrer le nom du gobelin");
                            nom = scanner.next();
                            scanner.nextLine();
                            monstre = new Gobelin(nom);
                            monstres.add(monstre);
                        }
                        case 3 -> {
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

                            monstre = new Monstre(nom, porteeAttaque, degatsAttaque, pointsDeVie, vitesse, force, dexterite, classeArmure, initiative);
                            monstres.add(monstre);
                        }
                    }
                    saisieValidee = true;
                }catch (Exception e){
                    System.out.println("Veuillez entrer un nombre valide");
                }
            }while(!saisieValidee);


            System.out.print("Creér un autre monstre ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            System.out.println("Valeur de continuer avant boucle : " + continuer);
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
                System.out.println("Les coordonées sont en dehors de la carte veuillez réessayer");
            }
        }
        return monstres;
    }
}
