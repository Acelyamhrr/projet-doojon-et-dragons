package personnages;

public class Roublard extends Personnage{

    private int pointsDeVie;

    public Roublard(String nom, Race race) {
        super(nom, race);
        this.pointsDeVie = 15;
    }
}
