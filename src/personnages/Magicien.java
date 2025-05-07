package personnages;

import equipements.Arme;

public class Magicien extends Personnage {

    public Magicien(String nom, Race race) {
        super(nom, race, 12);
    }

     @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Arme("Bâton", 3, 0)); // Un bâton avec un bonus d'attaque
        ajouterEquipement(new Arme("Fronde", 2, 0)); // Une fronde avec un bonus d'attaque
    }
}
