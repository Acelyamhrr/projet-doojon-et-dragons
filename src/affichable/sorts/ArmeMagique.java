package affichable.sorts;

import affichable.combattants.Combattants;
import affichable.combattants.personnages.Personnage;
import affichable.equipements.Arme;
import affichable.equipements.Equipement;

import java.util.ArrayList;

public class ArmeMagique extends Sort {
    private Arme armeCible = null;

    public ArmeMagique() {
        super("Arme Magique");
    }

    public void setArmeCible(Arme arme) {
        this.armeCible = arme;
    }

    @Override
    public void lancer(Personnage lanceur, ArrayList<Combattants> cibles) {
        if (armeCible == null) {
            System.out.println("Aucune arme n’a été sélectionnée pour le sort Arme Magique.");
            return;
        }

        if (cibles.size() != 1 || !cibles.get(0).getType().equals("p")) return;

        Personnage cible = (Personnage) cibles.get(0);

        if (!cible.getEquipements().contains(armeCible)) {
            System.out.println(cible.getNom() + " ne possède pas cette arme.");
            return;
        }

        armeCible.ajouterBonus(1);
        System.out.println(lanceur.getNom() + " utilise Arme Magique sur l’arme " + armeCible.getNom() + " de " + cible.getNom() + ". Bonus +1 ajouté.");

        armeCible = null; // reset après utilisation du sort
    }
}
