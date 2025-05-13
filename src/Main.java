import affichage.*;
import donjon.*;
import personnages.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("********************************************************************************");
        System.out.println("Création de la partie");
        System.out.println("********************************************************************************");
        System.out.println("BIENVENUE DANS DONJON ET DRAGONS !");

        // 1 creation de la carte
        AffichageCarte affichageCarte = new AffichageCarte(scanner);
        Donjon donjon = affichageCarte.afficherMap();  // contient la carte
        Carte carte = donjon.getCarte();

        // 2 creation des personnages
        AffichagePersonnage affichage = new AffichagePersonnage(scanner, donjon, carte);
        ArrayList<Personnage> personnages = affichage.afficher();  // création + retour liste

        // 3 placement
        MiseEnPlaceDonjon miseEnPlace = new MiseEnPlaceDonjon(donjon, personnages, carte);
        miseEnPlace.initialiser();

        // 4 afficher le donjon
        donjon.afficher();

        System.out.println("Partie initialisée !");
    }
}
