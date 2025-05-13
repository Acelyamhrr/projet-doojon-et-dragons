package affichage;

import donjon.Donjon;
import donjon.Position;
import personnages.Personnage;

import java.util.ArrayList;
import java.util.Random;

public class MiseEnPlaceDonjon {
    private final Donjon donjon;
    private final ArrayList<Personnage> personnages;
    private final Random random;

    public MiseEnPlaceDonjon(Donjon donjon, ArrayList<Personnage> personnages) {
        this.donjon = donjon;
        this.personnages = personnages;
        this.random = new Random();
    }

    public void initialiser() {
        genererInitiative();
        placerPersonnages();
        donjon.afficher();
        afficherOrdreInitiative();
    }

    private void genererInitiative() {
        for (Personnage p : personnages) {
            int initiative = random.nextInt(20) + 1 + p.getDexterite();
            p.setInitiative(initiative);
        }
        trierParInitiative();
    }

    private void trierParInitiative() {
        for (int i = 0; i < personnages.size() - 1; i++) {
            for (int j = 0; j < personnages.size() - 1 - i; j++) {
                if (personnages.get(j).getInitiative() < personnages.get(j + 1).getInitiative()) {
                    Personnage temp = personnages.get(j);
                    personnages.set(j, personnages.get(j + 1));
                    personnages.set(j + 1, temp);
                }
            }
        }
    }



}

