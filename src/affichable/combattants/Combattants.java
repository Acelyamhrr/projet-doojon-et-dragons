package affichable.combattants;

import affichable.Affichable;

public interface Combattants extends Affichable {
    String getNom();
    int getM_force();
    int getM_dexterite();
    int getM_classeArmure();
    int getM_pointsDeVie();
    int getM_porteeAttaque();
    int getM_degatsAttaque();
    void subirDegats(int degats);
    boolean estMort();
    int getM_vitesse();

    void setM_initiative(int m_initiative);
    int getM_initiative();

    String toString();

    void setPv(int pv);
}
