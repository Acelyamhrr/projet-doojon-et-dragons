package affichage;

import java.util.Scanner;
import donjon.Donjon;

public class AffichageCarte {
    private final Scanner scanner;

    public AffichageCarte (Scanner scanner){
        this.scanner = scanner;
    };

    public Donjon afficherMap(){
        System.out.println("=== Création du Donjon ===");
        System.out.print("Hauteur du donjon (entre 15 et 25) : ");
        int h = scanner.nextInt();

        System.out.print("Largeur du donjon : ");
        int l = scanner.nextInt();

        return new Donjon(h,l);
    }
}
