package personnages;

import equipements.Arme;

public class Roublard extends Personnage{

    public Roublard(String nom, Race race) {
        super(nom, race, 15);
    }

    @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Arme("Rapière")); // Une rapière avec un bonus d'attaque
        ajouterEquipement(new Arme("Arc court")); // Un arc court avec un bonus d'attaque
    }
}
