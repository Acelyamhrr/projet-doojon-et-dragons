package affichable;

/**
 * Interface pour tout ce qui peut être affiché sur la carte (personnages, monstres, objets ...)
 */
public interface Affichable {

    String getAffichage();      // ce qui sera affiché à l'écran ("Alt", "X" ...)
    int getM_x();     // ligne
    int getM_y();     // colonne
    void setPosition(int x, int y); // position sur la carte
    String getType();
}
