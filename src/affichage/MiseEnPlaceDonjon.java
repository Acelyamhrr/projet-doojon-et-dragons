package affichage;

import donjon.Carte;
import donjon.Donjon;
import personnages.Personnage;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MiseEnPlaceDonjon {
    private final Donjon donjon;
    private final Carte carte;
    private final ArrayList<Personnage> personnages;
    private final Random random;

    public MiseEnPlaceDonjon(Donjon donjon, ArrayList<Personnage> personnages, Carte carte) {
        this.donjon = donjon;
        this.personnages = personnages;
        this.random = new Random();
        this.carte = carte;
    }

    public void initialiser() {
        placerPersonnages();
        donjon.afficher();
    }

    private void placerPersonnages() {
        Scanner scanner = new Scanner(System.in);
        AffichagePersonnage affichage = new AffichagePersonnage(scanner, donjon, carte);
        for (Personnage p : personnages) {
            affichage.afficherPlacerPersonnage(p);
        }
    }



}

