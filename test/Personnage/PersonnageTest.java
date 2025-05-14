package Personnage;
import equipements.*;
import personnages.*;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


public class PersonnageTest {
    @Test
    public void testInitialisationPersonnage() {
        Personnage personnage = new Guerrier("John", Race.HUMAIN);

        assertEquals("John", personnage.getNom());
        assertEquals(20, personnage.getPointsDeVie());
        assertEquals(3, personnage.getEquipements().size()); // voir si si les équipements sont initialiser correctement
        // caractéristique initialiser donc > 0
        assertNotEquals(0, personnage.getForce());
        assertNotEquals(0, personnage.getDexterite());
        assertNotEquals(0, personnage.getVitesse());
        assertNotEquals(0, personnage.getInitiative());
    }

    @Test
    public void testAjouterEquipement() {
        Personnage personnage = new Guerrier("John", Race.HUMAIN);
        Equipement armure = new Armure("armure d'écailles");
        Equipement arme = new Arme("bâton");
        personnage.ajouterEquipement(armure);
        personnage.ajouterEquipement(arme);

        assertEquals(5, personnage.getEquipements().size()); // Vérifié si il y à bien 2 équipements qui ont été ajouté (3 de base)
    }


    @Test
    public void testCalculDegatsAttaque() {
        Personnage personnage = new Guerrier("John", Race.HUMAIN);
        Arme arme = new Arme("bâton");

        personnage.equiper(arme);

        // vérifié si les dégats en fonction de l'arme fonctionne
        int degats = personnage.getDegatsAttaque();

    }

}
