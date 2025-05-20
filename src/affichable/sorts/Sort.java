package affichable.sorts;

import affichable.combattants.Combattants;
import affichable.combattants.personnages.Personnage;

import java.util.ArrayList;

public abstract class Sort {
    private String m_nom;

    public Sort(String nom) {
        this.m_nom = nom;
    }

    public String getNom() {
        return m_nom;
    }

    public abstract void lancer(Personnage lanceur, ArrayList<Combattants> cible);
}
