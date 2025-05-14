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





}

