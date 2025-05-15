import affichage.*;
import monstres.Monstre;
import personnages.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("********************************************************************************");
        System.out.println("Création de la partie");
        System.out.println("********************************************************************************");
        System.out.println("BIENVENUE DANS DONJON ET DRAGONS !");

        ArrayList<Personnage> personnages = new ArrayList<>();
        ArrayList<Monstre> monstres = new ArrayList<>();

        MiseEnPlaceDonjon miseEnPlace = new MiseEnPlaceDonjon(null, personnages, monstres, null);
        miseEnPlace.generationComplete();

        System.out.println("\n********************************************************************************");
        System.out.println("La partie est terminée !");
        System.out.println("********************************************************************************");
    }
}
