package affichage;

import donjon.Carte;
import donjon.Donjon;
import monstres.Monstre;
import personnages.Personnage;


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MiseEnPlaceDonjon {
    private final Donjon donjon;
    private final Carte carte;
    private final ArrayList<Personnage> personnages;
    private final ArrayList<Monstre> monstres;
    private final Random random;

    public MiseEnPlaceDonjon(Donjon donjon, ArrayList<Personnage> personnages, ArrayList<Monstre> monstres,Carte carte) {
        this.donjon = donjon;
        this.personnages = personnages;
        this.monstres = monstres;
        this.random = new Random();
        this.carte = carte;
    }

    public void initialiserDeroulement(ArrayList<Personnage> personnages){
        int tour = 0;
        Scanner scanner = new Scanner(System.in);

        // 1 creation de la carte
        AffichageCarte affichageCarte = new AffichageCarte(scanner);
        Donjon donjon = affichageCarte.afficherMap();  // contient la carte
        Carte carte = donjon.getCarte();
        // 2 placement des obstacles
        AfficherObstacle afficherObstacle = new AfficherObstacle(scanner, donjon, carte);
        afficherObstacle.affichePlacerObstacle();

        AffichageEquipement affichageEquipement = new AffichageEquipement(scanner, donjon, carte);
        affichageEquipement.afficherPlacerArme();
        affichageEquipement.afficherPlacerArmure();
        // 4 creation des monstres
        AffichageMonstre affichageMonstre = new AffichageMonstre(scanner, donjon, carte);
        ArrayList<Monstre> monstres = affichageMonstre.creerMonstres();
        // 5 placement des persos et monstres
        MiseEnPlaceDonjon miseEnPlace = new MiseEnPlaceDonjon(donjon, personnages, monstres, carte);
        miseEnPlace.placerPersonnages();
        miseEnPlace.placerMonstres();
        // 4 afficher le donjon
        donjon.afficher();

        // 7. Lancement de la partie (combat tour par tour)

         // 8 Lancement de la partie
        AffichagePartie affichagePartie = new AffichagePartie(scanner, donjon, carte, personnages, monstres);
        affichagePartie.demarrerPartie();

    }




    public void placerPersonnages() {
        Scanner scanner = new Scanner(System.in);
        AffichagePersonnage affichage = new AffichagePersonnage(scanner, donjon, carte);
        for (Personnage p : personnages) {
            affichage.afficherPlacerPersonnage(p);
        }
    }

    public void placerMonstres(){
        Scanner scanner = new Scanner(System.in);
        AffichageMonstre affichage = new AffichageMonstre(scanner, donjon, carte);
        for (Monstre m : monstres) {
            affichage.afficherPlacerMonstres(m);
        }
    }

    public void generationComplete(){
        Scanner scanner = new Scanner(System.in);
        AffichageCarte affichage = new AffichageCarte(scanner);
        AffichagePersonnage affichagePersonnage = new AffichagePersonnage(scanner, donjon, carte);
        ArrayList<Personnage> personnages = affichagePersonnage.afficher();

        int tour = 0;
        while(tour < 3){
            if(affichage.genereationAutomatique()){
                AffichageCarte affichageCarte = new AffichageCarte(scanner);
                Donjon donjon = affichageCarte.afficherMap();  // contient la carte
                Carte carte = donjon.getCarte();
                ArrayList<Monstre> monstres = donjon.miseEnPlaceAleatoire(personnages);

                  // 8 Lancement de la partie
                AffichagePartie affichagePartie = new AffichagePartie(scanner, donjon, carte, personnages, monstres);
                affichagePartie.demarrerPartie();

            }else{
                initialiserDeroulement(personnages);
            }
            tour++;
        }
    }





}

