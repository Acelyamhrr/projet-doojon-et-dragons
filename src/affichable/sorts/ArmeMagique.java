package affichable.sorts;

import affichable.combattants.Combattants;
import affichable.combattants.personnages.Personnage;
import affichable.equipements.Arme;
import affichable.equipements.Equipement;

import java.util.ArrayList;

public class ArmeMagique extends Sort {
    private Arme m_armeCible;

    public ArmeMagique(Arme armeCible) {
        super("Arme Magique");
        this.m_armeCible = armeCible;
    }

    @Override
    public void lancer(Personnage lanceur, ArrayList<Combattants> cibles) {
        if (m_armeCible == null) {
            System.out.println("Aucune arme n’a été sélectionnée pour le sort Arme Magique.");
            return;
        }

        if (cibles.size() != 1 || !cibles.get(0).getType().equals("p")) return;

        Personnage cible = (Personnage) cibles.get(0);

        if (!cible.getEquipements().contains(m_armeCible)) {
            System.out.println(cible.getNom() + " ne possède pas cette arme.");
            return;
        }

        m_armeCible.ajouterBonus(1);
        System.out.println(lanceur.getNom() + " utilise Arme Magique sur l’arme " + m_armeCible.getNom() + " de " + cible.getNom() + ". Bonus +1 ajouté.");

        m_armeCible = null; // reset après utilisation du sort
    }
}
