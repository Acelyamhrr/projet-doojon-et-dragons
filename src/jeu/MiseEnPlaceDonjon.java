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
            int tour = 1;
            int victoires = 0;

            System.out.println("=== DÉBUT DU TOURNOI - 3 PARTIES ===");

            while (tour <= 3) {
                System.out.println("\n" + "=".repeat(50));
                System.out.println("         PARTIE " + tour + "/3");
                System.out.println("=".repeat(50));
                System.out.println("Victoires des héros : " + victoires);
                System.out.println();

                boolean herosGagnent;

                reinitialiserPersonnages(personnages);

                if (affichage.genereationAutomatique()) {
                    // Carte aléatoire
                    System.out.println("Mode automatique sélectionné...");
                    AffichageCarte affichageCarte = new AffichageCarte(m_scanner);
                    Donjon donjon = affichageCarte.afficherMap();
                    Carte carte = donjon.getCarte();
                    ArrayList<Monstre> monstres = donjon.miseEnPlaceAleatoire(personnages);
                    AffichagePartie affichagePartie = new AffichagePartie(m_scanner, donjon, carte, personnages, monstres);
                    affichagePartie.demarrerPartie();

                    herosGagnent = affichagePartie.getGagnant();
                } else {
                    // Carte manuelle
                    System.out.println("Mode manuel sélectionné...");
                    herosGagnent = initialiserDeroulement(personnages);
                }



                if (herosGagnent) {
                    victoires++;
                    System.out.println("*** PARTIE " + tour + " GAGNÉE ! ***");
                    System.out.println("Victoires : " + victoires + "/3");
                } else {
                    System.out.println("*** PARTIE " + tour + " PERDUE ! ***");
                    System.out.println("Les monstres ont gagné cette partie.");
                    System.out.println("Victoires actuelles : " + victoires + "/3");

                    // Vérifier si les héros peuvent encore gagner le donjon
                    int partiesRestantes = 3 - tour;
                    if (victoires + partiesRestantes < 2) {
                        System.out.println("*** ÉCHEC DU DONJON - Impossible d'obtenir 2 victoires sur 3 ***");
                        break;
                    }
                }

                tour++;


                if (tour <= 3) {
                    System.out.println("\nAppuyez sur Entrée pour continuer vers la partie suivante...");
                    m_scanner.nextLine();
                }
            }

            // Résultat final
            System.out.println("\n=== RÉSULTAT FINAL DU DONJON ===");
            if (victoires >= 2) {
                System.out.println("🎉 VICTOIRE ! Les héros ont remporté le donjon avec " + victoires + " victoire(s) sur 3 !");
            } else {
                System.out.println("💀 DÉFAITE ! Les héros n'ont remporté que " + victoires + " victoire(s) sur 3.");
            }

        } catch (Exception e) {
            System.out.println("Erreur lors de la génération  : " + e.getMessage());
        }
    }




    private void reinitialiserPersonnages(ArrayList<Personnage> personnages) {
        for (Personnage p : personnages) {
            p.reinitialiser();
            System.out.println(p.getNom() + " a été réinitialisé avec " + p.get_pointsDeVie() + " points de vie.");
        }
    }


}
