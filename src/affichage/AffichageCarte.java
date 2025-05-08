package affichage;
import java.util.Scanner;
import donjon.Donjon;
public class AffichageCarte {
    private final Scanner scanner;

    public AffichageCarte (Scanner scanner){
        this.scanner = scanner;
    };

    public void afficherMap(){

        System.out.println("=== Création du Donjon ===");
        System.out.print("Hauteur du donjon : ");
        int hauteur = scanner.nextInt();

        System.out.print("Largeur du donjon : ");
        int largeur = scanner.nextInt();

        Donjon donjon = new Donjon(hauteur, largeur);

        System.out.println("\nEntrez les positions des obstacles (ligne colonne), -1 pour arrêter :");
        System.out.println("\nEntrez les positions des obstacles (ligne colonne), -1 pour arrêter :");
    while (true) {
        System.out.print("Obstacle ligne (1 à " + hauteur + ") ou -1 pour arrêter : ");
        int ligne = scanner.nextInt();
        if (ligne == -1) break;

        System.out.print("Obstacle colonne (1 à " + largeur + ") : ");
        int colonne = scanner.nextInt();

        donjon.ajouterObstacle(ligne - 1, colonne - 1);
    }

        System.out.println("\n=== Donjon généré ===");
        donjon.afficher();

    }
}
