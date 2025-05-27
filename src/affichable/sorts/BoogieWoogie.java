package affichable.sorts;

import affichable.combattants.Combattants;
import affichable.combattants.personnages.Personnage;
import jeu.GestionTour;

import javax.swing.text.Position;
import java.util.ArrayList;

public class BoogieWoogie extends Sort{

    private GestionTour gestionnaire;

    public BoogieWoogie(GestionTour gestionnaire) {
        super("Boogie Woogie");
        this.gestionnaire = gestionnaire;
    }



    @Override
    public void lancer(Personnage lanceur, ArrayList<Combattants> cibles) {
        if (cibles.size() != 2) return;

        gestionnaire.echangerPositions(cibles.get(0), cibles.get(1));

        System.out.println(lanceur.getNom() + " utilise Boogie Woogie pour échanger les positions de " + cibles.get(0).getNom() + " et " + cibles.get(1).getNom());
    }

}
