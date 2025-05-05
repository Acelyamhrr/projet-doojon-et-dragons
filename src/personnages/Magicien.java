package personnages;

public class Magicien extends Personnage {
    private int pointsDeVie;

    public Magicien(String nom, Race race) {
        super(nom, race);
        this.pointsDeVie = 12;
    }
}
