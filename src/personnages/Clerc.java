package personnages;

public class Clerc extends Personnage {

    private int pointsDeVie;

    public Clerc(String nom, Race race) {
        super(nom, race);
        this.pointsDeVie = 16;
    }
}
