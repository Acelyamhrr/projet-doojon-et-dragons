package personnages;

import donjon.Affichable;
import equipements.*;

import java.util.ArrayList;
import java.util.Random;

public abstract class Personnage implements Affichable {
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

    private int x, y;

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
                sb.append("   - [").append(e.getTypeEquipement()).append("] ").append(e).append("\n");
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

    public int getDexterite() {
        return m_dexterite;
    }

    public void setInitiative(int initiative) {
        this.m_initiative = initiative;
    }

    public void attaquer(Personnage cible) {

        if (m_armeEquipee == null) {
            System.out.println(m_nom + " n'a pas d'arme équipée et ne peut pas attaquer !");
            return;
        }

        Random rnd = new Random();
        int jetAttaque = rnd.nextInt(20) + 1; // 1d20
        int bonus = m_armeEquipee.estDistance() ? m_dexterite : m_force;
        int totalAttaque = jetAttaque + bonus;

        System.out.println(m_nom + " attaque " + cible.getNom() + " avec " + m_armeEquipee);
        System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

        if (totalAttaque >= cible.getClasseArmure()) {
            int degats = m_armeEquipee.calculerDegats();
            cible.subirDegats(degats);
            System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degats + " PV.");
        } else {
            System.out.println(m_nom + " rate son attaque.");
        }
    }

    public void subirDegats(int degats) {
        m_pointsDeVie -= degats;
        System.out.println(m_nom + " subit " + degats + " dégâts.");

        if (m_pointsDeVie <= 0) {
            System.out.println(m_nom + " est **vaincu** !");
        }
    }

    public void seDeplacer(int distance) {
        int maxDeplacement = m_vitesse / 3;

        if (distance > maxDeplacement) {
            System.out.println(m_nom + " ne peut pas se déplacer aussi loin !");
        } else {
            System.out.println(m_nom + " se déplace de " + distance + " cases.");
        }
    }

    public void ramasserEquipement(Equipement e) {
        m_equipements.add(e);
        System.out.println(m_nom + " a ramassé : " + e.getNom());
    }

    public int getClasseArmure() {
        return m_armureEquipee != null ? m_armureEquipee.getClasseArmure() : 0;
    }

    public void equiper(Equipement e) {
        if ("Arme".equals(e.getTypeEquipement()) && m_armeEquipee == null) {
            m_armeEquipee = (Arme) e;
            System.out.println(m_nom + " équipe une nouvelle arme : " + e.getNom());
        } else if ("Armure".equals(e.getTypeEquipement()) && m_armureEquipee == null) {
            m_armureEquipee = (Armure) e;
            System.out.println(m_nom + " équipe une nouvelle armure : " + e.getNom());
        } else {
            System.out.println("Impossible d'équiper cet objet.");
        }
    }

    public int getPointsDeVie() {
        return m_pointsDeVie;
    }

    public int getInitiative() {
        return m_initiative;
    }

    @Override
    public String getAffichage() {
        if (m_nom == null || m_nom.length() < 3) {
            return m_nom != null ? m_nom.toUpperCase() : "";
        }
        return m_nom.substring(0, 3).toUpperCase();
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
