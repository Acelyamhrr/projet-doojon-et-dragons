import affichage.*;
import monstres.*;
import personnages.*;
import donjon.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);       // scanner global pour tout
        System.out.println("********************************************************************************\nCréation de la partie\n********************************************************************************");
        System.out.println("BIENVENUE DANS DOONJON ET DRAGONS !");

        // 1. Création manuelle de la carte
        AffichageCarte affichageCarte = new AffichageCarte(scanner);
        Donjon donjon = affichageCarte.afficherMap();

        // 2. Création des personnages (1 ou plusieurs)
        AffichagePersonnage affichagePersonnage = new AffichagePersonnage(scanner);
        ArrayList<Personnage> personnages = affichagePersonnage.afficher();
        System.out.println("Tous les personnages créés :");
        for (Personnage p : personnages) {
            System.out.println("- " + p.getNom());
        }

        // 3. Création des monstres
        AffichageMonstre affichageMonstre = new AffichageMonstre(scanner);
        ArrayList<Monstre> monstres = affichageMonstre.creerMonstres();
        System.out.println("Tous les personnages créés :");
        //for (Monstres m : monstres) {
        //    System.out.println("- " + m.getNom());
        //}

         // 3 placement
        //MiseEnPlaceDonjon miseEnPlace = new MiseEnPlaceDonjon(donjon, personnages, carte);
        //miseEnPlace.initialiser();

        // 5. Affichage du donjon
        donjon.afficher();

        System.out.println("Partie initialisée !");


    }

}