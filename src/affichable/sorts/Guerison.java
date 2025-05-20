package affichable.sorts;

import affichable.combattants.Combattants;
import affichable.combattants.personnages.Personnage;

import java.util.ArrayList;
import java.util.Random;

public class Guerison extends Sort{
    private Random rnd = new Random();

    public Guerison() {
        super("Guerison");
    }

    @Override
    public void lancer(Personnage lanceur, ArrayList<Combattants> cibles) {
        if (cibles.size() != 1 || !cibles.get(0).getType().equals("p")) return;
        Personnage cible = (Personnage) cibles.get(0); // getType assure que c'est un personnage
        int pv = rnd.nextInt(10) + 1; // 1d10
        int nouveauPV = pv;
        cible.setPV(pv);
        System.out.println(lanceur.getNom() + " lance Guerison sur " + cible.getNom() + " et lui rend " + pv + " PV.");
    }
}
