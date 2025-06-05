package affichable.combattants.monstres;
import affichable.combattants.Combattants;
import affichable.equipements.Equipement;
import jeu.carte.Carte;

public class Monstre implements Combattants {
    private String m_nom;
    private int m_porteeAttaque;
    private int m_degatsAttaque;
    private int m_pointsDeVie;
    private int m_vitesse;
    private int m_force;
    private int m_dexterite;
    private int m_classeArmure;
    private int m_initiative;
    private String m_type;

    private int x, y;


    public Monstre(String nom, String type, int porteeAttaque, int degatsAttaque,
                   int pointsDeVie, int vitesse, int force, int dexterite, int classeArmure, int initiative) {
        this.m_nom = nom;
        this.m_type = type;
        this.m_porteeAttaque = porteeAttaque;
        this.m_degatsAttaque = degatsAttaque;
        this.m_pointsDeVie = pointsDeVie;
        this.m_vitesse = vitesse;
        this.m_force = force;
        this.m_dexterite = dexterite;
        this.m_classeArmure = classeArmure;
        this.m_initiative = initiative;
    }

    public String getNomType() {
        return m_type;
    }

    @Override
    public String getAffichage() {
        return "\u001B[31m M \u001B[0m"; // code ascii du rouge
    }

    @Override
    public int getM_x() {
        return x;
    }

    @Override
    public int getM_y() {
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
    public int getM_force() {
        return m_force;
    }

    @Override
    public int getM_dexterite() {
        return m_dexterite;
    }

    @Override
    public int getM_classeArmure() {
        return m_classeArmure;
    }

    @Override
    public int getM_pointsDeVie() {
        return m_pointsDeVie;
    }


    @Override
    public int getM_porteeAttaque() {
        return m_porteeAttaque;
    }

    @Override
    public int getM_degatsAttaque() {
        return m_degatsAttaque;
    }

    @Override
    public void subirDegats(int degats) {
        m_pointsDeVie -= degats;
        if (m_pointsDeVie <= 0) {
            m_pointsDeVie = 0;
            System.out.println(m_nom + " est **vaincu** !");
        }
        System.out.println(m_nom + " a subi " + degats + " points de dégâts.\nPoints de vie restants : " + m_pointsDeVie);
    }

    @Override
    public void setM_initiative(int m_initiative) {
        this.m_initiative = m_initiative;
    }

    @Override
    public int getM_initiative() {
        return m_initiative;
    }

    @Override
    public String getType() {
        return "m";
    }

    @Override
    public boolean estMort() {
        if (m_pointsDeVie <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public int getM_vitesse() {
        return m_vitesse;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== FICHE DU MONSTRE ===\n");
        sb.append("Nom     : ").append(getNom()).append("\n");
        sb.append("Type    : ").append(getNomType()).append("\n");
        sb.append("PV      : ").append(getM_pointsDeVie()).append("\n");

        sb.append("\n>>> Caractéristiques\n");
        sb.append("Force     : ").append(getM_force()).append("\n");
        sb.append("Dextérité : ").append(getM_dexterite()).append("\n");
        sb.append("Vitesse   : ").append(getM_vitesse()).append("\n");
        sb.append("Classe d'Armure : ").append(getM_classeArmure()).append("\n");

        sb.append("\n>>> Capacités de Combat\n");
        sb.append("Portée d'Attaque : ").append(getM_porteeAttaque()).append("\n");
        sb.append("Dégâts d'Attaque : ").append(getM_degatsAttaque()).append("\n");

        sb.append("========================\n");
        return sb.toString();
    }

    @Override
    public void setPv(int pv) {
        m_pointsDeVie += pv;
    }


    public void deplacerAvecEquipement(Carte carte, int xDepart, int yDepart, int xArrivee, int yArrivee, Equipement equipement) {
        carte.getCase(xDepart, yDepart).retirerCombattant();
        setPosition(xArrivee, yArrivee);
        carte.ajouterAffichable(this);
        carte.ajouterAffichable(equipement);
        System.out.println("Seuls les personnages peuvent équiper des objets.");
    }


}
