package jeu;

import affichage.*;
import jeu.carte.Carte;
import affichable.combattants.monstres.Monstre;
import affichable.combattants.personnages.Personnage;


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MiseEnPlaceDonjon {
    private final Donjon m_donjon;
    private final Carte m_carte;
    private final ArrayList<Personnage> m_personnages;
    private final ArrayList<Monstre> m_monstres;
    private final Random m_random;
    private Scanner m_scanner = new Scanner(System.in);

    public MiseEnPlaceDonjon(Donjon donjon, ArrayList<Personnage> personnages, ArrayList<Monstre> monstres,Carte carte) {
        this.m_donjon = donjon;
        this.m_personnages = personnages;
        this.m_monstres = monstres;
        this.m_random = new Random();
        this.m_carte = carte;
    }

    public boolean initialiserDeroulement(ArrayList<Personnage> personnages){
        try {
            // setup
            AffichageCarte affichageCarte = new AffichageCarte(m_scanner);
            Donjon donjon = affichageCarte.afficherMap();
            Carte carte = donjon.getCarte();

            AfficherObstacle afficherObstacle = new AfficherObstacle(m_scanner, donjon, carte);
            afficherObstacle.affichePlacerObstacle();

            AffichageEquipement affichageEquipement = new AffichageEquipement(m_scanner, donjon, carte);
            affichageEquipement.afficherPlacerArme();
            affichageEquipement.afficherPlacerArmure();

            AffichageMonstre affichageMonstre = new AffichageMonstre(m_scanner, donjon, carte);
            ArrayList<Monstre> monstres = affichageMonstre.creerMonstres();

            MiseEnPlaceDonjon miseEnPlace = new MiseEnPlaceDonjon(donjon, personnages, monstres, carte);
            miseEnPlace.placerPersonnages();
            miseEnPlace.placerMonstres();

            donjon.afficher();

            AffichagePartie affichagePartie = new AffichagePartie(m_scanner, donjon, carte, personnages, monstres);
            affichagePartie.demarrerPartie();

            return affichagePartie.getGagnant();
        } catch (Exception e) {
            System.out.println("Erreur initialisation : " + e.getMessage());
            return false;
        }
    }

    public void placerPersonnages() {
        try {
            AffichagePersonnage affichage = new AffichagePersonnage(m_scanner, m_donjon, m_carte);
            for (Personnage p : m_personnages) {
                affichage.afficherPlacerPersonnage(p);
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors du placement des personnages : " + e.getMessage());
        }
    }

    public void placerMonstres(){
        try {
            AffichageMonstre affichage = new AffichageMonstre(m_scanner, m_donjon, m_carte);
            for (Monstre m : m_monstres) {
                affichage.afficherPlacerMonstres(m);
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors du placement des monstres : " + e.getMessage());
        }
    }

    public void generationComplete() {
        try {
            AffichageCarte affichage = new AffichageCarte(m_scanner);
            AffichagePersonnage affichagePersonnage = new AffichagePersonnage(m_scanner, m_donjon, m_carte);
            ArrayList<Personnage> personnages = affichagePersonnage.afficher();
            int tour = 0;

            while (tour < 3) {
                boolean herosGagnent;
                if (affichage.genereationAutomatique()) {
                    // Carte aléatoire
                    AffichageCarte affichageCarte = new AffichageCarte(m_scanner);
                    Donjon donjon = affichageCarte.afficherMap();
                    Carte carte = donjon.getCarte();
                    ArrayList<Monstre> monstres = donjon.miseEnPlaceAleatoire(personnages);
                    AffichagePartie affichagePartie = new AffichagePartie(m_scanner, donjon, carte, personnages, monstres);
                    affichagePartie.demarrerPartie();

                    herosGagnent = affichagePartie.getGagnant();
                } else {
                    // Carte manuelle
                    herosGagnent = initialiserDeroulement(personnages);
                }
                if (!herosGagnent) {
                    System.out.println("Victoire des monstres");
                    break;
                }
                tour++;
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la génération  : " + e.getMessage());
        }
    }
}
