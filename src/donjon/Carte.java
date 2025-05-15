package donjon;

import personnages.Personnage;

public class Carte {
    private int hauteur;
    private int largeur;
    private Case[][] grille;
    private Affichable nonVisible;

    // ACCEDER A UNE CASE : case = carte.getCase(5, 2);
    // UTILISER UNE CASE : case.getContenu()
    // VOIR CE QU'IL Y A DANS UNE CASE : case.estLibre
    public Carte(int hauteur, int largeur) {
        this.hauteur = hauteur;
        this.largeur = largeur;
        grille = new Case[hauteur][largeur];

        // initialiser chaque case
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = new Case();
            }
        }
    }

    /**
     * Vérifier si une position est valide sur la carte
     */
    public boolean dansLimites(int x, int y) {
        return x >= 0 && y>= 0 && x < hauteur && y < largeur;
    }

    /**
     * place un obstacle sur la case
     */
    public boolean placerObstacle(int x, int y) {
        if (dansLimites(x,y) && grille[x][y].estLibre()) {
            grille[x][y].placerObstacle();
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

        Case c = grille[x][y];

        // si la case contient un équipement et on place un combattant
        if (c.getContenu() != null && c.getContenu().getType().equals("eq") && (a.getType().equals("m") || (a.getType().equals("p")))){
            this.nonVisible = c.getContenu();       // on stocke l'équipement dans nonVisible
            c.placerNonVisible(nonVisible);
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
            grille[x][y].vider();
        }
    }

    /**
     * affiche la carte en console avec les coordonnées
     */
    public void afficher() {
        System.out.print("   ");
        for (int col = 0; col < largeur; col++) {
            System.out.printf(" %c ", 'A' + col);
        }
        System.out.println();

        for (int i = 0; i < hauteur; i++) {
            System.out.printf("%2d |", i + 1); // afficher les nombres sur le côté
            for (int j = 0; j < largeur; j++) {
                System.out.print(grille[i][j].getAffichage()); // afficher les . et obstacles
            }
            System.out.println("|"); // afficher les limites de la grille
        }
    }

    public int getHauteur() {
        return hauteur;
    }

    public int getLargeur() {
        return largeur;
    }

    public Case getCase(int x, int y) {
        return grille[x][y];
    }

}