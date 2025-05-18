package jeu;
import affichable.Affichable;
import affichable.equipements.Arme;
import affichable.equipements.Armure;
import affichable.equipements.Equipement;
import jeu.carte.Carte;
import jeu.carte.Case;
import affichable.combattants.monstres.Dragon;
import affichable.combattants.monstres.Gobelin;
import affichable.combattants.monstres.Monstre;
import affichable.combattants.personnages.Personnage;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Le donjon contient une carte + la liste des entités.
 */
public class Donjon {
    private final Carte m_carte;
    private List<Affichable> m_entites;       // sert à trouver toutes les choses posées sur la carte (monstres, persos, équipements ..)
    private final Random m_rnd = new Random();

    public Donjon(int hauteur, int largeur) {
        this.m_carte = new Carte(hauteur, largeur);
        this.m_entites = new ArrayList<>();
    }

    /**
     * Tente de trouver une case libre aléatoire sur la carte
     */
    private int[] trouverCaseLibre() {
        for (int essais = 0; essais < 1000; essais ++) {
            int x = m_rnd.nextInt(m_carte.getHauteur());
            int y = m_rnd.nextInt(m_carte.getLargeur());
            Case c = m_carte.getCase(x,y);
            if (c.estLibre()) {
                return new int[]{x, y};
            }
        }
        return null;        // échec après trop d'essais
    }

    /**
     * Mise en place automatique d'une partie complète
     */
    public ArrayList<Monstre> miseEnPlaceAleatoire(ArrayList<Personnage> personnages){

        ArrayList<Monstre> monstres = new ArrayList<>();

        // Obstacles aléatoires
        int pourcentage = 5;
        int nbObstacle = (m_carte.getHauteur() * m_carte.getLargeur() * pourcentage) / 100;
        for (int i = 0; i<=nbObstacle; i++) {
            int[] pos = trouverCaseLibre();
            if (pos != null) {
                m_carte.placerObstacle(pos[0], pos[1]);
            }
        }

        // Ajouter 2 monstres
        Monstre m1 = new Dragon("D1");
        int[] pos = trouverCaseLibre();
        if (pos != null) {
            m1.setPosition(pos[0], pos[1]);
            ajouterEntite(m1);
        }
        monstres.add(m1);

        Monstre m2 = new Gobelin("G1");
        pos = trouverCaseLibre();
        if (pos != null) {
            m2.setPosition(pos[0], pos[1]);
            ajouterEntite(m2);
        }
        monstres.add(m2);

        // ajouter les personnages
        for (Personnage p : personnages) {
            pos = trouverCaseLibre();
            if (pos != null) {
                p.setPosition(pos[0], pos[1]);
                ajouterEntite(p);
            }
        }
        // Ajouter 2 équipements
        for (int i = 1; i <= 2; i++) {
            Equipement e = new Arme("épée longue");
            pos = trouverCaseLibre();
            if (pos != null) {
                e.setPosition(pos[0], pos[1]);
                ajouterEntite(e);
            }
        }
        for (int i = 1; i <= 2; i++) {
            Equipement e = new Armure("demi-plate");
            pos = trouverCaseLibre();
            if (pos != null) {
                e.setPosition(pos[0], pos[1]);
                ajouterEntite(e);
            }
        }

        // Afficher
        afficher();
        return monstres;
    }



    /**
     * Ajt une entité à la fois dans la liste et sur la carte
     */
    public boolean ajouterEntite(Affichable a) {
        if (m_carte.ajouterAffichable(a)) {
            m_entites.add(a);
            return true;
        }
        return false;
    }

    /**
     * Afficher l'état actuel du donjon
     */
    public void afficher() {
        m_carte.afficher();
    }

    public Carte getCarte() {
        return m_carte;
    }

    public List<Affichable> getEntites() {
        return m_entites;
    }
}
