package donjon;

import personnages.Personnage;

public class Carte {
    private int hauteur;
    private int largeur;
    private Case[][] grille;

    public Carte(int hauteur, int largeur) {
        this.hauteur = hauteur;
        this.largeur = largeur;
        grille = new Case[hauteur][largeur];
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = new Case();
            }
        }
    }

    public void placerObstacle(int ligne, int colonne) {
        grille[ligne][colonne].placerObstacle();
    }

    public void ajouterAffichable(Affichable a) {
        Position pos = a.getPosition();
        grille[pos.getLigne()][pos.getColonne()].setContenu(a);
    }

    public void placerPersonnage(Personnage perso, int x, int y) {

    }

    public void afficher() {
        // afficher les charactères ascii pour la longueur
        System.out.print("   ");
        for (int i = 0; i < largeur; i++) {
            System.out.printf(" %c ", (char) ('A' + i)); // cast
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
}