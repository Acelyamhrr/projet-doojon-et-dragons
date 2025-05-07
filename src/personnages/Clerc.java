package personnages;

import equipements.Arme;
import equipements.Armure;

public class Clerc extends Personnage {

    public Clerc(String nom, Race race) {
        super(nom, race, 16);
    }

    @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Arme("Masse d'armes", 4, 0)); // Une masse d'armes avec un bonus d'attaque
        ajouterEquipement(new Armure("Armure d'écailles", 0, 5)); // Armure d'écailles avec un bonus de défense
        ajouterEquipement(new Arme("Arbalète légère", 3, 0)); // Une arbalète légère avec un bonus d'attaque
        }

}
