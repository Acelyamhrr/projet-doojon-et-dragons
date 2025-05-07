package personnages;

import equipements.Arme;

public class Roublard extends Personnage{

    public Roublard(String nom, Race race) {
        super(nom, race, 15);
    }

    @Override
    protected void equiperDeBase() {
        ajouterEquipement(new Arme("Rapière", 4, 0)); // Une rapière avec un bonus d'attaque
        ajouterEquipement(new Arme("Arc court", 3, 0)); // Un arc court avec un bonus d'attaque
    }
}
