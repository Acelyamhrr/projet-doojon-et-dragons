import affichage.*;
import donjon.*;
import monstres.Monstre;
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

        // 2 placement des obstacles
        AfficherObstacle afficherObstacle = new AfficherObstacle(scanner, donjon, carte);
        afficherObstacle.affichePlacerObstacle();

        // 3 placement des equipements
        AffichageEquipement affichageEquipement = new AffichageEquipement(scanner, donjon, carte);
        affichageEquipement.afficherPlacerArme();
        affichageEquipement.afficherPlacerArmure();

        // 4 creation des personnages
        AffichagePersonnage affichage = new AffichagePersonnage(scanner, donjon, carte);
        ArrayList<Personnage> personnages = affichage.afficher();  // création + retour liste

        // 5 creation des monstres
        AffichageMonstre affichageMonstre = new AffichageMonstre(scanner, donjon, carte);
        ArrayList<Monstre> monstres = affichageMonstre.creerMonstres();

        // 6 placement des persos et monstres
        MiseEnPlaceDonjon miseEnPlace = new MiseEnPlaceDonjon(donjon, personnages, monstres, carte);
        miseEnPlace.placerPersonnages();
        miseEnPlace.placerMonstres();

        // 7 afficher le donjon
        donjon.afficher();

        // 8 Lancement de la partie
        AffichagePartie affichagePartie = new AffichagePartie(scanner, donjon, carte, personnages, monstres);
        affichagePartie.demarrerPartie();


        System.out.println("\n********************************************************************************");
        System.out.println("La partie est terminée !");
        System.out.println("********************************************************************************");
    }
}
