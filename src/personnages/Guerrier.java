package personnages;

import equipements.Arme;
import equipements.Armure;

public class Guerrier extends Personnage{

    public Guerrier(String nom, Race race) {
        super(nom, race, 20);
    }

    @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Armure("Cotte de mailles", 0, 6)); // Armure avec défense
        ajouterEquipement(new Arme("Épée longue", 5, 0)); // Une épée avec un bonus d'attaque
        ajouterEquipement(new Arme("Arbalète légère", 3, 0)); // Une arbalète légère avec un bonus d'attaque
    }
}
