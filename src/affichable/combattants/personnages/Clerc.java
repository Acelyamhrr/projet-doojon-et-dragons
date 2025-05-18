package affichable.combattants.personnages;

import affichable.equipements.Arme;
import affichable.equipements.Armure;

public class Clerc extends Personnage {

    public Clerc(String nom, Race race) {
        super(nom, race, 16);
    }

    @Override
    public void equiperDeBase() {
        ajouterEquipement(new Arme("Masse d'armes"));
        ajouterEquipement(new Armure("Armure d'écailles"));
        ajouterEquipement(new Arme("Arbalète légère"));
    }

}
