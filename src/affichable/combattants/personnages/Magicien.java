package affichable.combattants.personnages;

import affichable.equipements.Arme;
import affichable.sorts.BoogieWoogie;
import affichable.sorts.Guerison;

public class Magicien extends Personnage {

    public Magicien(String nom, Race race) {
        super(nom, race, 12);
    }

     @Override
    public void equiperDeBase() {
        ajouterEquipement(new Arme("Bâton")); // Un bâton avec un bonus d'attaque
        ajouterEquipement(new Arme("Fronde")); // Une fronde avec un bonus d'attaque
    }

    @Override
    public String getRace() {
        return "Magicien";
    }


}
