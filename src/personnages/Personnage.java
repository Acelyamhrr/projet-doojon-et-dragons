package personnages;

import equipements.*;

import java.util.ArrayList;
import java.util.Random;

public abstract class Personnage {
    private StringBuilder txtCaracteristiques = new StringBuilder();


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
    }

    // méthode pour intit les caractéristiques du pero
    private void initialiserCaracteristiques() {
        txtCaracteristiques.append("Calcul des caractéristiques :\n");

        Random rnd = new Random();
        //génération aléatoire d'une val de base (4d4 + 3 points + points par rapport aux races)
        int points = rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + 3;

        switch (m_race) {
            case HUMAIN -> {
                m_force = points + 2;
                m_dexterite = points + 2;
                m_vitesse = points + 2;
                m_initiative = points + 2;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 2 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 2 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 2 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 2 = ").append(m_initiative).append("\n");
            }

            case NAIN -> {
                m_force = points + 6;
                m_dexterite = points;
                m_vitesse = points;
                m_initiative = points;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 6 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 0 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 0 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 0 = ").append(m_initiative).append("\n\n");
            }

            case ELFE -> {
                m_force = points;
                m_dexterite = points + 6;
                m_vitesse = points;
                m_initiative = points;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 0 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 6 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 0 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 0 = ").append(m_initiative).append("\n\n");
            }

            case HALFELIN -> {
                m_force = points;
                m_dexterite = points + 4;
                m_vitesse = points + 2;
                m_initiative = points;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 0 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 4 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 2 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 0 = ").append(m_initiative).append("\n\n");
            }
        }
    }

    // pour afficher le perso
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Personnage: ").append(m_nom).append("\n");
        sb.append("Race: ").append(m_race).append("\n");

        sb.append("\n").append(txtCaracteristiques);

        sb.append("Équipement initial :\n");

        if (armureEquipee != null) {
            sb.append("  - Armure : ").append(armureEquipee).append("\n");
        } else {
            sb.append("  - Armure : aucune\n");
        }

        if (armeEquipee != null) {
            sb.append("  - Arme : ").append(armeEquipee).append("\n");
        } else {
            sb.append("  - Arme : aucune\n");
        }

        sb.append("  - Inventaire : ");
        if (equipements.isEmpty()) {
            sb.append("aucun\n");
        } else {
            for (Equipement equipement : equipements) {
                if (equipement != armeEquipee && equipement != armureEquipee) {
                    sb.append(equipement).append(" | ");
                }
            }
            sb.append("\n");
    }

        return sb.toString();

    }



    protected abstract void equiperDeBase();

    public String getNom() {
        return m_nom;
    }
}
