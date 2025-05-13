package monstres;
import donjon.Affichable;

public class Monstre implements Affichable{
    private String m_nom;
    private String m_espece;
    private Integer m_pointsDeVie;
    private Integer m_force;
    private Integer m_dexterite;
    private Integer m_classeArmure;
    private Integer m_initiative;
    private String m_attaque;
    private Integer m_porteeAttaque;

    private int x, y;


    public Monstre(String nom, String espece, Integer pointsDeVie,Integer force, Integer dexterite, Integer classeArmure, Integer porteeAttaque, Integer initiative, String attaque) {
        m_nom = nom;
        m_espece = espece;
        m_pointsDeVie = pointsDeVie;
        m_force = force;
        m_dexterite = dexterite;
        m_classeArmure = classeArmure;
        m_porteeAttaque = porteeAttaque;
        m_attaque = attaque;
        m_initiative = initiative;
    }

    public String attaquer(String cible) { // A ajouter : enlever les pdv à la cible
        return m_nom + " attaque " + cible + " avec " + m_attaque + " !";
    }

    public String seDeplacer(int distance) { // A ajouter : ce déplacer dans la grille
        return m_nom + " se déplace de " + distance + " mètres.";
    }

    public String getPseudo() {
        return "Monstre: " + m_nom + " (Espèce: " + m_espece + ")";
    }


    @Override
    public String getAffichage() {
        return "X(";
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
