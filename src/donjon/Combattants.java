package donjon;

public interface Combattants extends Affichable{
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
    int getX();
    int getY();
    void setPosition(int x, int y);

    void setInitiative(int initiative);
    int getInitiative();

    String getType(); // "p" pour personnage, "m" pour monstre

}
