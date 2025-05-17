package personnages;

import donjon.Affichable;
import donjon.Combattants;
import equipements.*;

import java.util.ArrayList;
import java.util.Random;

public abstract class Personnage implements Combattants {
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
        sb.append("Nom     : ").append(getNom()).append("\n");
        sb.append("Race    : ").append(m_race).append("\n");
        sb.append("PV      : ").append(getPointsDeVie()).append("\n");

        sb.append("\n>>> Caractéristiques\n");
        sb.append("Force     : ").append(getForce()).append("\n");
        sb.append("Dextérité : ").append(getDexterite()).append("\n");
        sb.append("Vitesse   : ").append(getVitesse()).append("\n");
        sb.append("Classe d'Armure : ").append(getClasseArmure()).append("\n");

        sb.append("\n>>> Équipement\n");

        sb.append("• Armure équipée : ");
        if (m_armureEquipee != null) {
            sb.append(m_armureEquipee.toString()).append("\n");
        } else {
            sb.append("aucune\n");
        }

        sb.append("• Arme équipée : ");
        if (m_armeEquipee != null) {
            sb.append(m_armeEquipee.toString()).append("\n");
        } else {
            sb.append("aucune\n");
        }

        sb.append("\n• Inventaire : ");
        boolean aAutresEquipements = false;
        for (Equipement e : m_equipements) {
            if (e != m_armureEquipee && e != m_armeEquipee) {
                if (!aAutresEquipements) {
                    sb.append("\n");
                    aAutresEquipements = true;
                }
                sb.append("   - [").append(e.getTypeEquipement()).append("] ").append(e.toString()).append("\n");
            }
        }
        if (!aAutresEquipements) {
            sb.append("aucun\n");
        }

        sb.append("============================\n");
        return sb.toString();
    }

    public abstract void equiperDeBase();

    public void equiper(Equipement e) {
        if ("Arme".equals(e.getTypeEquipement())) {
            // Si le personnage a déjà une arme équipée, on la remet dans l'inventaire
            if (m_armeEquipee != null) {
                m_equipements.add(m_armeEquipee);       // remet l'ancienne arme dans l'inventaire
                System.out.println(m_nom + " a remis son ancienne arme dans l'inventaire : " + m_armeEquipee.getNom());
            }

            // nouvelle arme
            m_armeEquipee = (Arme) e;
            System.out.println(m_nom + " équipe une nouvelle arme : " + e.getNom());

            // modificateur de vitesse
            m_vitesse -= m_armeEquipee.getModificateurVitesse(); // Diminue la vitesse en fonction de l'arme
            System.out.println("Modificateur de vitesse dû à l'arme : " + m_armeEquipee.getModificateurVitesse());

        }
        else if ("Armure".equals(e.getTypeEquipement())) {
            if (m_armureEquipee != null) {
                m_equipements.add(m_armureEquipee);
                System.out.println(m_nom + " a remis son ancienne armure dans l'inventaire : " + m_armureEquipee.getNom());
            }

            m_armureEquipee = (Armure) e;
            System.out.println(m_nom + " équipe une nouvelle armure : " + e.getNom());

            m_vitesse -= m_armureEquipee.getModificateurVitesse();
            System.out.println("Modificateur de vitesse dû à l'armure : " + m_armureEquipee.getModificateurVitesse());
        }
        else {
            System.out.println("Cet équipement n'est pas compatible.");
        }

    }


    @Override
    public String getAffichage() {
        if (m_nom == null || m_nom.length() < 3) {
            return m_nom != null ? m_nom.toUpperCase() : "";
        }
        return m_nom.substring(0, 3).toUpperCase();
    }

    @Override
    public boolean estMort() {
        if (m_pointsDeVie <= 0) {
            return true;
        }
        return false;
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

    @Override
    public String getNom() {
        return m_nom;
    }

    @Override
    public int getForce() {
        return m_force;
    }

    @Override
    public int getDexterite() {
        return m_dexterite;
    }

    @Override
    public int getClasseArmure() {
        return (m_armureEquipee != null) ? m_armureEquipee.getClasseArmure() : 0;
    }

    @Override
    public int getPointsDeVie() {
        return m_pointsDeVie;
    }

    @Override
    public int getPorteeAttaque() {
        if (m_armeEquipee == null) {
            System.out.println(m_nom + " n'a pas d'arme équipée et ne peut pas attaquer !");
            return 0;
        }

        return m_armeEquipee.getPortee();
    }

    @Override
    public int getDegatsAttaque() {
        if (m_armeEquipee == null) {
            System.out.println(m_nom + " n'a pas d'arme équipée et ne peut pas attaquer !");
            return 0;  // Si pas d'arme, pas d'attaque
        }
        String formule = m_armeEquipee.getDegats();
        String[] parts = formule.split("d");
        int nbDes = Integer.parseInt(parts[0]); // Nombre de dés
        int faces = Integer.parseInt(parts[1]); // Nombre de faces du dé

        int totalDegats = 0;
        Random rnd = new Random();

        // Lancer les dés
        for (int i = 0; i < nbDes; i++) {
            totalDegats += rnd.nextInt(faces) + 1;
        }

        return totalDegats;
    }

    @Override
    public void subirDegats(int degats) {
        m_pointsDeVie -= degats;
        if (m_pointsDeVie <= 0) {
            System.out.println(m_nom + " est **vaincu** !");
        }
        System.out.println(m_nom + " a subi " + degats + " points de dégâts.\nPoints de vie restants : " + m_pointsDeVie);
    }

    @Override
    public void setInitiative(int initiative) {
        this.m_initiative = initiative;
    }

    @Override
    public int getInitiative() {
        return m_initiative;
    }

    @Override
    public String getType() {
        return "p";
    }

    public Arme getArmeEquipee() {
        return m_armeEquipee;
    }

    @Override
    public int getVitesse() {
        return m_vitesse;
    }

    public ArrayList<Equipement> getEquipements() {
        return m_equipements;
    }

}
