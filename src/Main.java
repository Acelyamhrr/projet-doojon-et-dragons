import affichage.*;
import personnages.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String args[]){
      //  Scanner scanner = new Scanner(System.in);       // scanner global pour tout
        System.out.println("********************************************************************************\nCréation de la partie\n********************************************************************************");
        System.out.println("BIENVENUE DANS DOONJON ET DRAGONS !");

        /* CRÉATION DES PERSONNAGES
        AffichagePersonnage affichagePersonnage = new AffichagePersonnage(scanner);
        ArrayList<Personnage> personnages = affichagePersonnage.afficher();
        System.out.println("Tous les personnages créés :");
        for (Personnage p : personnages) {
            System.out.println("- " + p.getNom());
        }
        */
        // CRÉATION DES MONSTRES

        /*
        AffichageMonstre affichageMonstre = new AffichageMonstre("Donjon 1", scanner);
        affichageMonstre.configurerMonstres();
        affichageMonstre.afficherMonstres();
        */
        // Affichage de la carte
        /*
        AffichageCarte carte = new AffichageCarte(scanner);
        carte.afficherMap();
        */

        AffichageDée de = new AffichageDée();
        System.out.println(de.afficherDe());
       // scanner.close();

    }

}