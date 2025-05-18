package affichable.combattants;

import affichable.Affichable;

public interface Combattants extends Affichable {
    String getNom();
    int getForce();
    int getDexterite();
    int getClasseArmure();
    int getPointsDeVie();
    int getPorteeAttaque();
    int getDegatsAttaque();
    void subirDegats(int degats);
    boolean estMort();
    int getVitesse();

    void setInitiative(int initiative);
    int getInitiative();

    String toString();
}
