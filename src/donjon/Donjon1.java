/*package donjon;

import java.util.Random;

public class Donjon1 {
    private int largeur;
    private int hauteur;
    private char[][] grille;

    // constructeur pour création du donjon par défaut
    public Donjon() {
        this.largeur = 20;
        this.hauteur = 20;
        this.grille = new char[hauteur][largeur];
        initialiserParDefaut();

        genererCarte();
    }

    private void genererCarte() {
        //initialisation de la carte avec les cases vides
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = '.';
            }
        }

        Random rnd = new Random();
        for (int i = 0; i < (largeur * hauteur) / 10; i++) {
            int x = rnd.nextInt(hauteur);
            int y = rnd.nextInt(largeur);
            grille[x][y] = '#'; // obstacle
        }
    }

}
*/