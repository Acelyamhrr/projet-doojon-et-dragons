package personnages;

import equipements.Arme;
import equipements.Armure;

public class Guerrier extends Personnage{

    public Guerrier(String nom, Race race) {
        super(nom, race, 20);
    }

    @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Armure("Cotte de mailles")); // Armure avec défense
        ajouterEquipement(new Arme("Épée longue")); // Une épée avec un bonus d'attaque
        ajouterEquipement(new Arme("Arbalète légère")); // Une arbalète légère avec un bonus d'attaque
    }
}
