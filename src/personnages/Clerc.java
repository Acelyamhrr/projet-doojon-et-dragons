package personnages;

import equipements.Arme;
import equipements.Armure;

public class Clerc extends Personnage {

    public Clerc(String nom, Race race) {
        super(nom, race, 16);
    }

    @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Arme("Masse d'armes")); // Une masse d'armes avec un bonus d'attaque
        ajouterEquipement(new Armure("Armure d'écailles")); // Armure d'écailles avec un bonus de défense
        ajouterEquipement(new Arme("Arbalète légère")); // Une arbalète légère avec un bonus d'attaque
        }

}
