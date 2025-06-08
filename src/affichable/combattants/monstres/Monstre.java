package affichable.combattants.monstres;
import affichable.Affichable;
import affichable.combattants.Combattants;
import affichable.equipements.Equipement;
import jeu.carte.Carte;
import jeu.carte.Case;

public class Monstre extends Combattants {
    private String m_type;

    public Monstre(String nom, String type, int porteeAttaque, int degatsAttaque,
                   int pointsDeVie, int vitesse, int force, int dexterite, int classeArmure, int initiative) {
        super(nom, force, dexterite, classeArmure, pointsDeVie, porteeAttaque, degatsAttaque, vitesse, initiative);
        this.m_type = type;
    }

    public String getNomType() {
        return m_type;
    }

    @Override
    public String getAffichage() {
        return "\u001B[31m M \u001B[0m"; // code ascii du rouge
    }

    @Override
    public String getType() {
        return "m";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== FICHE DU MONSTRE ===\n");
        sb.append("Nom     : ").append(getNom()).append("\n");
        sb.append("Type    : ").append(getNomType()).append("\n");
        sb.append("PV      : ").append(get_pointsDeVie()).append("\n");

        sb.append("\n>>> Caractéristiques\n");
        sb.append("Force     : ").append(get_force()).append("\n");
        sb.append("Dextérité : ").append(get_dexterite()).append("\n");
        sb.append("Vitesse   : ").append(get_vitesse()).append("\n");
        sb.append("Classe d'Armure : ").append(get_classeArmure()).append("\n");

        sb.append("\n>>> Capacités de Combat\n");
        sb.append("Portée d'Attaque : ").append(get_porteeAttaque()).append("\n");
        sb.append("Dégâts d'Attaque : ").append(get_degatsAttaque()).append("\n");

        sb.append("========================\n");
        return sb.toString();
    }

    public void deplacerAvecEquipement(Carte carte, int xDepart, int yDepart, int xArrivee, int yArrivee, Equipement equipement) {
        carte.getCase(xDepart, yDepart).retirerCombattant();
        setPosition(xArrivee, yArrivee);
        carte.ajouterAffichable(this);
        carte.ajouterAffichable(equipement);
        System.out.println("Seuls les personnages peuvent équiper des objets.");
    }








    @Override
    public void seDeplacer(Carte carte, int ligne, int colonne, boolean veutEquiper) {
        Case destination = carte.getCase(ligne, colonne);
        Affichable contenu = destination.getContenu();

        if (contenu == null) {
            deplacerVers(carte, ligne, colonne);
        }
        else if (contenu.getType().equals("eq")) {
            Equipement equipement = (Equipement) contenu;
            deplacerAvecEquipement(carte, m_x, m_y, ligne, colonne, equipement);
        } else {
            System.out.println("La case (" + (ligne + 1) + ", " + (colonne + 1) + ") est occupée par " + contenu.getAffichage() + ". Déplacement impossible.");
        }
    }

}