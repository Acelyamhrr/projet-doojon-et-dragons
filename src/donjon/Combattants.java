package donjon;

public interface Combattants {
    String getNom();
    int getForce();
    int getDexterite();
    int getClasseArmure();
    int getPointsDeVie();
    int getPorteeAttaque();
    int getDegatsAttaque();
    void subirDegats(int degats);

    void setInitiative(int initiative);
    int getInitiative();

    String getType(); // "p" pour personnage, "m" pour monstre

}
