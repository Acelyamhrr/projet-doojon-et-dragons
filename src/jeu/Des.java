package jeu;

import java.util.Random;


// ON APPELLE AVEC Dés.lancer("3d7"));
public class Des {

    private final int m_nbLances;
    private final int m_nbFaces;
    private static final Random rnd = new Random();

     public Des(String notation) {
        notation = notation.toLowerCase();

        String[] parties = notation.split("d");
        if (parties.length != 2) {
            throw new IllegalArgumentException("Notation invalide : " + notation + " (format attendu : NdM)");
        }

        m_nbLances = Integer.parseInt(parties[0]);
        m_nbFaces = Integer.parseInt(parties[1]);
    }

    public int lancer() {
        int total = 0;
        for (int i = 0; i < m_nbLances; i++) {
            total += rnd.nextInt(m_nbFaces) + 1;
        }
        return total;
    }

    public static int lancer(String notation) {
        return new Des(notation).lancer();
    }

}
