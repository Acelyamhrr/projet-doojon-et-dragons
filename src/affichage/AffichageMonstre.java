package affichage;

import monstres.Dragon;
import monstres.Gobelin;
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

    // Configuration des monstres pour le maitre du jeux
    public ArrayList<Monstre> creerMonstres() {
        System.out.println("********************************************************************************\nConfiguration des monstres\n********************************************************************************");
        ArrayList<Monstre> monstres = new ArrayList<>();

        boolean continuer = true;
        while (continuer) {
            System.out.print("Entrez l'espèce du monstre (Dragon / Gobelin / Autre / Quit pour arrêter) : ");
            String espece = scanner.nextLine();

            if (espece.equals("Quit") || espece.equals("quit") || espece.equals("QUIT")) {
                break;
            }

            System.out.print("Nom du monstre : ");
            String nomMonstre = scanner.nextLine();

            Monstre monstre;

            if (espece.equals("Dragon") || espece.equals("dragon") || espece.equals("DRAGON")) {
                monstre = new Dragon(nomMonstre);
            } else if (espece.equals("Gobelin") || espece.equals("gobelin") || espece.equals("GOBELIN")) {
                monstre = new Gobelin(nomMonstre);
            } else {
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

                monstre = new Monstre(nomMonstre, porteeAttaque, degatsAttaque, pointsDeVie, vitesse, force, dexterite, classeArmure, initiative);
            }

            monstres.add(monstre);
            System.out.println(nomMonstre + " ajouté !");

            // continuer ?
            System.out.print("Creér un autre monstre ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            System.out.println("Valeur de continuer avant boucle : " + continuer);
            System.out.println();
        }
        return monstres;
    }
}
