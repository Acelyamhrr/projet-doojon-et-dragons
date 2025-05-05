package personnages;

public class Guerrier extends Personnage{

    private int pointsDeVie;

    public Guerrier(String nom, Race race) {
        super(nom, race);
        this.pointsDeVie = 20;
    }
}
