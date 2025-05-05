package personnages;

import java.util.Random;

public class Personnage {
    private String nom;
    private Race race;
    private int pointsDeVie;
    private int force;
    private int dexterite;
    private int vitesse;
    private int initiative;

    public Personnage(String nom, Race race) {
        this.nom = nom;
        this.race = race;
        this.initialiserCaracteristiques();
    }

    // méthode pour intit les caractéristiques du pero
    private void initialiserCaracteristiques() {
        Random rnd = new Random();
        //génération aléatoire d'une val de base (4d4 + 3 points + points par rapport aux races)
        int points = rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + 3;

        switch (race) {
            case HUMAIN -> {
                force = points + 2;
                dexterite = points + 2;
                vitesse = points + 2;
                initiative = points + 2;
            }

            case NAIN -> {
                force = points + 6;
                dexterite = points;
                vitesse = points;
                initiative = points;
            }

            case ELFE -> {
                force = points;
                dexterite = points + 6;
                vitesse = points;
                initiative = points;
            }

            case HALFELIN -> {
                force = points;
                dexterite = points + 4;
                vitesse = points + 2;
                initiative = points;
            }
        }
    }

    // pour afficher le perso
    @Override
    public String toString() {
        return "Personnage: " + nom + "\nRace: " + race + "\nPoints de vie: " + pointsDeVie + "\nForce: " + force + "\nDexterite: " + dexterite + "\nVitesse: " + vitesse + "\nInitiative: " + initiative;
    }
}
