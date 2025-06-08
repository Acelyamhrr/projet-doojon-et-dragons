package affichable.combattants;

import affichable.Affichable;
import jeu.carte.Carte;

import java.util.Random;

public abstract class Combattants implements Affichable {
    protected String m_nom;
    protected int m_force;
    protected int m_dexterite;
    protected int m_classeArmure;
    protected int m_pointsDeVie;
    protected int m_porteeAttaque;
    protected int m_degatsAttaque;
    protected int m_vitesse;
    protected int m_initiative;
    protected int m_x, m_y;

    // Constructeur
    public Combattants(String nom, int force, int dexterite, int classeArmure,
                       int pointsDeVie, int porteeAttaque, int degatsAttaque,
                       int vitesse, int initiative) {
        this.m_nom = nom;
        this.m_force = force;
        this.m_dexterite = dexterite;
        this.m_classeArmure = classeArmure;
        this.m_pointsDeVie = pointsDeVie;
        this.m_porteeAttaque = porteeAttaque;
        this.m_degatsAttaque = degatsAttaque;
        this.m_vitesse = vitesse;
        this.m_initiative = initiative;
    }

    // Constructeur simplifié (pour les cas où certaines valeurs sont calculées après)
    public Combattants(String nom) {
        this.m_nom = nom;
    }

    // Getters
    public String getNom() {
        return m_nom;
    }

    public int get_force() {
        return m_force;
    }

    public int get_dexterite() {
        return m_dexterite;
    }

    public int get_classeArmure() {
        return m_classeArmure;
    }

    public int get_pointsDeVie() {
        return m_pointsDeVie;
    }

    public int get_porteeAttaque() {
        return m_porteeAttaque;
    }

    public int get_degatsAttaque() {
        return m_degatsAttaque;
    }

    public int get_vitesse() {
        return m_vitesse;
    }

    public int getM_initiative() {
        return m_initiative;
    }

    public int get_x() {
        return m_x;
    }

    public int get_y() {
        return m_y;
    }

    // Setters
    public void set_initiative(int m_initiative) {
        this.m_initiative = m_initiative;
    }

    public void setPv(int pv) {
        this.m_pointsDeVie += pv;
    }

    public void setPosition(int x, int y) {
        this.m_x = x;
        this.m_y = y;
    }

    // Méthodes concrètes communes
    public void subirDegats(int degats) {
        m_pointsDeVie -= degats;
        if (m_pointsDeVie <= 0) {
            m_pointsDeVie = 0;
            System.out.println(m_nom + " est **vaincu** !");
        }
        System.out.println(m_nom + " a subi " + degats + " points de dégâts.\nPoints de vie restants : " + m_pointsDeVie);
    }

    public boolean estMort() {
        return m_pointsDeVie <= 0;
    }

    // Méthodes abstraites que les sous-classes doivent implémenter
    public abstract String getType();
    public abstract String getAffichage();
    public abstract String toString();






    public void genererInitiative(Random random) {
        int initiative = random.nextInt(20) + 1 + get_dexterite();
        set_initiative(initiative);
    }

    public boolean estPrioritaireA(Combattants autre) {
        return this.m_initiative > autre.m_initiative;
    }

    public void deplacerVers(Carte carte, int nouvelleX, int nouvelleY) {
        carte.getCase(m_x, m_y).retirerCombattant(); // m_x et m_y : coordonnées actuelles
        setPosition(nouvelleX, nouvelleY);
        carte.ajouterAffichable(this);
        System.out.println(getNom() + " s'est déplacé en (" + (nouvelleX + 1) + ", " + (nouvelleY + 1) + ")");
    }

    public abstract void seDeplacer(Carte carte, int ligne, int colonne, boolean veutEquiper);


    public void echangerPositionAvec(Combattants autre, Carte carte) {
        int ancienX = this.get_x();
        int ancienY = this.get_y();
        int autreX = autre.get_x();
        int autreY = autre.get_y();

        carte.getCase(ancienX, ancienY).retirerCombattant();
        carte.getCase(autreX, autreY).retirerCombattant();

        this.setPosition(autreX, autreY);
        autre.setPosition(ancienX, ancienY);

        carte.ajouterAffichable(this);
        carte.ajouterAffichable(autre);
    }






}