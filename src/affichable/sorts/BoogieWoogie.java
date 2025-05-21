package affichable.sorts;

import affichable.combattants.Combattants;
import affichable.combattants.personnages.Personnage;

import javax.swing.text.Position;
import java.util.ArrayList;

public class BoogieWoogie extends Sort{

    public BoogieWoogie() {
        super("Boogie Woogie");
    }


    @Override
    public void lancer(Personnage lanceur, ArrayList<Combattants> cibles) {
        if (cibles.size() != 2) {
            return;
        }

        Combattants c1 = cibles.get(0);
        Combattants c2 = cibles.get(1);

        int x1 = c1.getM_x();
        int y1 = c1.getM_y();
        int x2 = c2.getM_x();
        int y2 = c2.getM_y();

        c1.setPosition(x2, y2);
        c2.setPosition(x1, y1);

        System.out.println(lanceur.getNom() + " utilise Boogie Woogie pour échanger les positions de " + c1.getNom() + " et " + c2.getNom());
    }
}
