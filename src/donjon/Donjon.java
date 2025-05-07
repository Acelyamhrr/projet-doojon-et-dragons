package donjon;
import java.util.ArrayList;
import java.util.List;

public class Donjon {
    private Carte carte;
    private List<Affichable> entites;

    public Donjon(int hauteur, int largeur) {
        this.carte = new Carte(hauteur, largeur);
        this.entites = new ArrayList<>();
    }

    public void ajouterObstacle(int ligne, int colonne) {
        carte.placerObstacle(ligne, colonne);
    }

    public void ajouterAffichable(Affichable a) {
        entites.add(a);
        carte.ajouterAffichable(a);
    }

    public void afficher() {
        carte.afficher();
    }
}
