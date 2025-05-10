package personnages;

import equipements.Arme;
import equipements.Armure;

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
