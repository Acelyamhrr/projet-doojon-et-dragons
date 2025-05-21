package affichable.combattants.personnages;

import affichable.equipements.Arme;
import affichable.equipements.Armure;

public class Guerrier extends Personnage{

    public Guerrier(String nom, Race race) {
        super(nom, race, 20);
    }

    @Override
    public void equiperDeBase() {
        ajouterEquipement(new Armure("Cotte de mailles")); // Armure avec défense
        ajouterEquipement(new Arme("Épée longue")); // Une épée avec un bonus d'attaque
        ajouterEquipement(new Arme("Arbalète légère")); // Une arbalète légère avec un bonus d'attaque
    }

    @Override
    public String getRace() {
        return "Guerrier";
    }
}
