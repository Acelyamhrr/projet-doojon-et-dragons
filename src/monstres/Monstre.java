package monstres;
import donjon.Affichable;
import donjon.Combattants;

import java.awt.Color;

public class Monstre implements Combattants {
    private String m_nom;
    private int porteeAttaque;
    private int degatsAttaque;
    private int pointsDeVie;
    private int vitesse;
    private int force;
    private int dexterite;
    private int classeArmure;
    private int initiative;
    private String m_type = "Monstre";

    private int x, y;


    public Monstre(String nom, String type, int porteeAttaque, int degatsAttaque,
                   int pointsDeVie, int vitesse, int force, int dexterite, int classeArmure, int initiative) {
        this.m_nom = nom;
        this.m_type = type;
        this.porteeAttaque = porteeAttaque;
        this.degatsAttaque = degatsAttaque;
        this.pointsDeVie = pointsDeVie;
        this.vitesse = vitesse;
        this.force = force;
        this.dexterite = dexterite;
        this.classeArmure = classeArmure;
        this.initiative = initiative;
    }

    public String getNomType() {
        return m_type;
    }

    @Override
    public String getAffichage() {
        return "\u001B[31m M \u001B[0m"; // code ascii du rouge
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
        return force;
    }

    @Override
    public int getDexterite() {
        return dexterite;
    }

    @Override
    public int getClasseArmure() {
        return classeArmure;
    }

    @Override
    public int getPointsDeVie() {
        return pointsDeVie;
    }

    @Override
    public int getPorteeAttaque() {
        return porteeAttaque;
    }

    @Override
    public int getDegatsAttaque() {
        return degatsAttaque;
    }

    @Override
    public void subirDegats(int degats) {
        pointsDeVie -= degats;
        if (pointsDeVie <= 0) {
            pointsDeVie = 0;
            System.out.println(m_nom + " est **vaincu** !");
        }
        System.out.println(m_nom + " a subi " + degats + " points de dégâts.\nPoints de vie restants : " + pointsDeVie);
    }

    @Override
    public void setInitiative(int initiative) {
        this.initiative = initiative;
    }

    @Override
    public int getInitiative() {
        return initiative;
    }

    @Override
    public String getType() {
        return "m";
    }

    @Override
    public boolean estMort() {
        if (pointsDeVie <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public int getVitesse() {
        return vitesse;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== FICHE DU MONSTRE ===\n");
        sb.append("Nom     : ").append(getNom()).append("\n");
        sb.append("Type    : ").append(getNomType()).append("\n");
        sb.append("PV      : ").append(getPointsDeVie()).append("\n");

        sb.append("\n>>> Caractéristiques\n");
        sb.append("Force     : ").append(getForce()).append("\n");
        sb.append("Dextérité : ").append(getDexterite()).append("\n");
        sb.append("Vitesse   : ").append(getVitesse()).append("\n");
        sb.append("Classe d'Armure : ").append(getClasseArmure()).append("\n");

        sb.append("\n>>> Capacités de Combat\n");
        sb.append("Portée d'Attaque : ").append(getPorteeAttaque()).append("\n");
        sb.append("Dégâts d'Attaque : ").append(getDegatsAttaque()).append("\n");

        sb.append("========================\n");
        return sb.toString();
    }


}
