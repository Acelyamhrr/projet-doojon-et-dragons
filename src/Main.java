import affichage.AffichageCarte;
import affichage.AffichageMonstre;
import affichage.AffichagePersonnage;
import personnages.*;

import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);       // scanner global pour tout

        System.out.println("Bienvenue dans DOOnjon et Dragons");

        // CRÉATION DES PERSONNAGES
        AffichagePersonnage affichagePersonnage = new AffichagePersonnage(scanner);
        affichagePersonnage.afficher();

        // CRÉATION DES MONSTRES
        AffichageMonstre affichageMonstre = new AffichageMonstre("Donjon 1", scanner);
        affichageMonstre.configurerMonstres();
        affichageMonstre.afficherMonstres();

        // Affichage de la carte
        AffichageCarte carte = new AffichageCarte(scanner);
        carte.afficherMap();



        scanner.close();

    }

}