package affichage;
import java.util.Scanner;
import donjon.Donjon;
public class AffichageCarte {
    public AffichageCarte (){};

    public void afficherMap(){
        System.out.println("Bienvenue dans DOOnjon et Dragons");
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Création du Donjon ===");
        System.out.print("Hauteur du donjon : ");
        int hauteur = scanner.nextInt();

        System.out.print("Largeur du donjon : ");
        int largeur = scanner.nextInt();

        Donjon donjon = new Donjon(hauteur, largeur);

        System.out.println("\nEntrez les positions des obstacles (ligne colonne), -1 pour arrêter :");
        while (true) {
            System.out.print("Obstacle ligne (0 à " + (hauteur - 1) + ") : ");
            int ligne = scanner.nextInt()-1;

            if (ligne == -2) break;

            System.out.print("Obstacle colonne (0 à " + (largeur - 1) + ") : ");
            int colonne = scanner.nextInt()-1;
            donjon.ajouterObstacle(ligne, colonne);
        }

        System.out.println("\n=== Donjon généré ===");
        donjon.afficher();

    }
}
