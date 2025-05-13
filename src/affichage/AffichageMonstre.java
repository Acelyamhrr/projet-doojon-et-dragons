package affichage;

import monstres.Dragon;
import monstres.Monstre;
import personnages.Personnage;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AffichageMonstre {
    private final Scanner scanner;

    public AffichageMonstre(Scanner scanner) {
        this.scanner = scanner;
    }
    /*
    // Configuration des monstres pour le maitre du jeux
    public void ArrayList<Monstre> creerMonstres() {
        System.out.println("********************************************************************************\nConfiguration des monstres pour le donjon : " + nom + "\n********************************************************************************");
        ArrayList<Monstre> monstres = new ArrayList<>();

        boolean continuer = true;
        while (continuer) {
            System.out.print("Entrez l'espèce du monstre (Dragon / Gobelin / Quit pour arrêter) : ");
            String espece = scanner.nextLine();

            if (espece.equalsIgnoreCase("Quit")) {
                break;
            }

            System.out.print("Nom du monstre : ");
            String nom = scanner.nextLine();

            System.out.print("Points de vie : ");
            int pointsDeVie = scanner.nextInt();

            System.out.print("Force : ");
            int force = scanner.nextInt();

            System.out.print("Dextérité : ");
            int dexterite = scanner.nextInt();

            System.out.print("Classe d'armure : ");
            int classeArmure = scanner.nextInt();

            System.out.print("Initiative : ");
            int initiative = scanner.nextInt();

            scanner.nextLine();

            System.out.print("Type d'attaque : ");
            String attaque = scanner.nextLine();

            System.out.print("Portée de l'attaque : ");
            int porteeAttaque = scanner.nextInt();

            scanner.nextLine();

            Monstre monstre;
            if (espece.equalsIgnoreCase("Dragon")) {
                monstre = new Monstre(nom, espece, pointsDeVie, force, dexterite, classeArmure,porteeAttaque, initiative, attaque);
            } else {

                monstre = new Monstre(nom, espece, pointsDeVie, force, dexterite, classeArmure,porteeAttaque, initiative, attaque);
            }
            monstres.add(m);
            System.out.println("Monstre ajouté !");
        }
    }


    public void afficherMonstres() {
        System.out.println("Monstres présents dans le donjon : " + nom);
        for (Monstre monstre : monstres) {
            System.out.println(monstre.getPseudo());
        }
    }

     */
}
