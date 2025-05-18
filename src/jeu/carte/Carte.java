package jeu.carte;

import affichable.Affichable;
import jeu.carte.Case;

public class Carte {
    private int m_hauteur;
    private int m_largeur;
    private Case[][] m_grille;
    private Affichable m_nonVisible;

    // ACCEDER A UNE CASE : case = carte.getCase(5, 2);
    // UTILISER UNE CASE : case.getContenu()
    // VOIR CE QU'IL Y A DANS UNE CASE : case.estLibre
    public Carte(int hauteur, int largeur) {
        this.m_hauteur = hauteur;
        this.m_largeur = largeur;
        m_grille = new Case[hauteur][largeur];

        // initialiser chaque case
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                m_grille[i][j] = new Case();
            }
        }
    }

    /**
     * Vérifier si une position est valide sur la carte
     */
    public boolean dansLimites(int x, int y) {
        return x >= 0 && y>= 0 && x < m_hauteur && y < m_largeur;
    }

    /**
     * place un obstacle sur la case
     */
    public boolean placerObstacle(int x, int y) {
        if (dansLimites(x,y) && m_grille[x][y].estLibre()) {
            m_grille[x][y].placerObstacle();
            return true;
        }
        return false;
    }

    /**
     * ajoute un objet affichable sur la case, si libre
     * @param a
     */
    public boolean ajouterAffichable(Affichable a) {
        int x = a.getX();
        int y = a.getY();
        if (!dansLimites(x,y)) {
            return false;
        }

        Case c = m_grille[x][y];

        // si la case contient un équipement et on place un combattant
        if (c.getContenu() != null && c.getContenu().getType().equals("eq") && (a.getType().equals("m") || (a.getType().equals("p")))){
            this.m_nonVisible = c.getContenu();       // on stocke l'équipement dans nonVisible
            c.placerNonVisible(m_nonVisible);
            c.vider();
        }

        if (c.estLibre()) {
            c.placerContenu(a);
            return true;
        }
        return false;
    }

    /**
     * vide une case
     */
    public void viderCase(int x, int y) {
        if (dansLimites(x,y)) {
            m_grille[x][y].vider();
        }
    }

    /**
     * affiche la carte en console avec les coordonnées
     */
    public void afficher() {
        System.out.print("   ");
        for (int col = 0; col < m_largeur; col++) {
            System.out.printf(" %c ", 'A' + col);
        }
        System.out.println();

        for (int i = 0; i < m_hauteur; i++) {
            System.out.printf("%2d |", i + 1); // afficher les nombres sur le côté
            for (int j = 0; j < m_largeur; j++) {
                System.out.print(m_grille[i][j].getAffichage()); // afficher les . et obstacles
            }
            System.out.println("|"); // afficher les limites de la grille
        }
    }

    public int getHauteur() {
        return m_hauteur;
    }

    public int getLargeur() {
        return m_largeur;
    }

    public Case getCase(int x, int y) {
        return m_grille[x][y];
    }

}
