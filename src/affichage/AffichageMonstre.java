package affichage;

import monstres.Dragon;
import monstres.Monstre;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AffichageMonstre {
    private String nom;
    private List<Monstre> monstres;
    private Scanner scanner;

    public AffichageMonstre(String nom, Scanner scanner) {
        this.nom = nom;
        this.scanner = scanner;
        this.monstres = new ArrayList<>();
    }

    // Ajouter un monstre sur la grille
    public void ajouterMonstre(Monstre monstre) {
        monstres.add(monstre);
    }

    // Configuration des monstres pour le maitre du jeux
    public void configurerMonstres() {
        System.out.println("********************************************************************************\nConfiguration des monstres pour le donjon : " + nom + "\n********************************************************************************");

        while (true) {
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

            scanner.nextLine(); // Consommer le retour à la ligne

            System.out.print("Type d'attaque : ");
            String attaque = scanner.nextLine();

            System.out.print("Portée de l'attaque : ");
            int porteeAttaque = scanner.nextInt();

            scanner.nextLine(); // Consommer le retour à la ligne

            Monstre monstre;
            if (espece.equalsIgnoreCase("Dragon")) {
                monstre = new Dragon(nom, espece, pointsDeVie, force, dexterite, classeArmure,porteeAttaque, initiative, attaque);
            } else {

                monstre = new Monstre(nom, espece, pointsDeVie, force, dexterite, classeArmure,porteeAttaque, initiative, attaque);
            }

            ajouterMonstre(monstre);
            System.out.println("Monstre ajouté !");
        }
    }


    public void afficherMonstres() {
        System.out.println("Monstres présents dans le donjon : " + nom);
        for (Monstre monstre : monstres) {
            System.out.println(monstre.getPseudo());
        }
    }
}
