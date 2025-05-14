package monstres;
import donjon.Affichable;
import java.awt.Color;

public class Monstre implements Affichable{
    private String m_nom;
    private int porteeAttaque;
    private int degatsAttaque;
    private int pointsDeVie;
    private int vitesse;
    private int force;
    private int dexterite;
    private int classeArmure;
    private int initiative;

    private int x, y;


    public Monstre(String nom, int porteeAttaque, int degatsAttaque,
                   int pointsDeVie, int vitesse, int force, int dexterite, int classeArmure, int initiative) {
        this.m_nom = nom;
        this.porteeAttaque = porteeAttaque;
        this.degatsAttaque = degatsAttaque;
        this.pointsDeVie = pointsDeVie;
        this.vitesse = vitesse;
        this.force = force;
        this.dexterite = dexterite;
        this.classeArmure = classeArmure;
        this.initiative = initiative;
    }

    public void attaquer(String cible) {
        System.out.println(m_nom + " attaque " + cible + " avec une portée de " + porteeAttaque + " et inflige " + degatsAttaque + " dégâts !");
    }

    public void seDeplacer(int distance) {
        System.out.println(m_nom + " se déplace de " + distance + " mètres.");
    }

    public String getNom() {
        return m_nom;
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
}
