package personnages;

import equipements.*;

import java.util.ArrayList;
import java.util.Random;

public abstract class Personnage {
    private String m_nom;
    private Race m_race;
    private int m_pointsDeVie;
    private int m_force;
    private int m_dexterite;
    private int m_vitesse;
    private int m_initiative;
    private ArrayList<Equipement> equipements;
    private Arme armeEquipee;
    private Armure armureEquipee;


    public Personnage(String nom, Race race) {
        this.m_nom = nom;
        this.m_race = race;
        this.equipements = new ArrayList<>();
        this.initialiserCaracteristiques();
        equiperDeBase();
    }

    public Personnage(String nom, Race race, int pointsDeVie) {
        this.m_nom = nom;
        this.m_race = race;
        this.initialiserCaracteristiques();
        this.equipements = new ArrayList<>();
        this.m_pointsDeVie = pointsDeVie;
        equiperDeBase();
    }

    public void ajouterEquipement(Equipement equipement) {
        equipements.add(equipement);
        System.out.println(equipement.getNom() + " a été ajouté.");
    }

    // méthode pour intit les caractéristiques du pero
    private void initialiserCaracteristiques() {
        Random rnd = new Random();
        //génération aléatoire d'une val de base (4d4 + 3 points + points par rapport aux races)
        int points = rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + 3;

        switch (m_race) {
            case HUMAIN -> {
                m_force = points + 2;
                m_dexterite = points + 2;
                m_vitesse = points + 2;
                m_initiative = points + 2;
            }

            case NAIN -> {
                m_force = points + 6;
                m_dexterite = points;
                m_vitesse = points;
                m_initiative = points;
            }

            case ELFE -> {
                m_force = points;
                m_dexterite = points + 6;
                m_vitesse = points;
                m_initiative = points;
            }

            case HALFELIN -> {
                m_force = points;
                m_dexterite = points + 4;
                m_vitesse = points + 2;
                m_initiative = points;
            }
        }
    }

    // pour afficher le perso
    @Override
    public String toString() {
        StringBuilder equip = new StringBuilder();
        for (Equipement equipement : equipements) {
        equip.append(equipement.toString()).append("\n");
        }

        return "Personnage: " + m_nom + "\nRace: " + m_race + "\nPoints de vie: " + m_pointsDeVie + "\nForce: " + m_force + "\nDexterite: " + m_dexterite + "\nVitesse: " + m_vitesse + "\nInitiative: " + m_initiative + "\nEquipements: " + equip + "\n";
    }

    protected abstract void equiperDeBase();
}
