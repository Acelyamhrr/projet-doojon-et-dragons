package affichable.equipements;

import affichable.Affichable;

public abstract class Equipement implements Affichable {
    private final String m_nom;

    private int x, y;

    public Equipement(String nom) {
        this.m_nom = nom;
    }

    public String getNom() {
        return m_nom;
    }

    public abstract String getTypeEquipement();

    @Override
    public String toString() {
        return m_nom;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getM_x() {
        return x;
    }

    public int getM_y() {
        return y;
    }

    public String getAffichage() {
        return " # ";
    }

    public String getType() {
        return "eq";
    }

    public int getModificateurVitesse() {
        return 0; // pas de modificateur de vitesse par défaut
    }



}
