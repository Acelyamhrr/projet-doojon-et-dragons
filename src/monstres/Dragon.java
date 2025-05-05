package monstres;

public class Dragon extends Monstre {


    public Dragon(String nom, String espece, Integer pointsDeVie,Integer force, Integer dexterite, Integer classeArmure, Integer porteeAttaque, Integer initiative, String attaque) {
        super(nom, "Dragon", pointsDeVie, force, dexterite, classeArmure,porteeAttaque, initiative, attaque);
    }


    @Override
    public String attaquer(String cible) { // A ajouter : enlever les pdv à la cible
        return getPseudo() + " crache du feu sur " + cible + " !";
    }



}