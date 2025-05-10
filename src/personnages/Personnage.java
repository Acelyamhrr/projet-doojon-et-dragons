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
    private ArrayList<Equipement> m_equipements;
    private Arme m_armeEquipee;
    private Armure m_armureEquipee;

    public Personnage(String nom, Race race, int pointsDeVie) {
        this.m_nom = nom;
        this.m_race = race;
        this.initialiserCaracteristiques();
        this.m_equipements = new ArrayList<>();
        this.m_pointsDeVie = pointsDeVie;
        equiperDeBase();
    }

    public void ajouterEquipement(Equipement equipement) {
        m_equipements.add(equipement);
    }

    // méthode pour intit les caractéristiques du pero
    public void initialiserCaracteristiques() {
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

        sb.append("=== FICHE DU PERSONNAGE ===\n");
        sb.append("Nom     : ").append(m_nom).append("\n");
        sb.append("Race    : ").append(m_race).append("\n\n");

        sb.append(">>> Caractéristiques\n");
        sb.append(txtCaracteristiques).append("\n");

        sb.append(">>> Équipement\n");

        sb.append("• Armure : ");
        sb.append(m_armureEquipee != null ? m_armureEquipee : "aucune").append("\n");

        sb.append("• Arme   : ");
        sb.append(m_armeEquipee != null ? m_armeEquipee : "aucune").append("\n");

        sb.append("• Inventaire : ");
        boolean aAutresEquipements = false;
        for (Equipement e : m_equipements) {
            if (e != m_armeEquipee && e != m_armureEquipee) {
                if (!aAutresEquipements) {
                    sb.append("\n");
                    aAutresEquipements = true;
                }
                sb.append("   - [")
                  .append(e.getClass().getSimpleName())
                  .append("] ")
                  .append(e)
                  .append("\n");
            }
        }
        if (!aAutresEquipements) {
            sb.append("aucun\n");
        }

        sb.append("============================\n");
        return sb.toString();
    }

    public abstract void equiperDeBase();

    public String getNom() {
        return m_nom;
    }
}
