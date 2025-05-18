package jeu.carte;

import affichable.Affichable;

/**
 * une case du donjon : peut contenir un obstacle ou un élément affichable
 */
public class Case {
    private boolean m_obstacle = false;
    private Affichable m_contenu;     // qu'est ce qui est sur la case ? (perso, objet ...)
    private Affichable m_nonVisible;

    public Case() {
    }

    /**
     * vérifie si la case est libre (pas d'obstacle / contenu)
     */
    public boolean estLibre() {
        return !m_obstacle && m_contenu == null;
    }

    public void placerObstacle()  {
        m_obstacle = true;
    }

    public void placerContenu(Affichable a) {
        m_contenu = a;
    }

    public void placerNonVisible(Affichable a) {
        this.m_nonVisible = a;
    }

    public void vider() {
        m_contenu = null;
    }

    /**
     * ce qui sera affiché à l'écran :
     * - [ ] : obstacle
     * - nom/initiale : contenu
     * - . : vide
     */
    public String getAffichage() {
        if (m_obstacle) return "[ ]";

        if (m_contenu != null) {
            // Si c’est un personnage ou monstre, on affiche ça en priorité
            String type = m_contenu.getType();
            if (type.equals("p") || type.equals("m")) {
                return m_contenu.getAffichage();
            }
            return m_contenu.getAffichage();
        }
        return " . ";
    }

    public Affichable getContenu() {
        return m_contenu;
    }
    public Affichable getNonVisible() {return m_nonVisible;}
    public boolean estObstacle() {
        return m_obstacle;
    }
    public void retirerCombattant() {
        this.vider();
    }
}
