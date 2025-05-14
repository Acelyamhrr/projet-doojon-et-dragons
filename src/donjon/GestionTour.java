package donjon;

import equipements.Equipement;
import monstres.Monstre;
import personnages.Personnage;

import java.util.Random;

import java.util.ArrayList;

public class GestionTour {
    private ArrayList<Combattants> combattants;
    private int indexActuel;
    private Random random;

    public GestionTour(ArrayList<Combattants> combattants) {
        this.combattants = combattants;
        this.random = new Random();
        this.indexActuel = 0;

        // trier les combattants par initiative
        genererInitiative();
    }

    // tri à bulle pour trier par initiative
    private void genererInitiative() {
        for (Combattants c : combattants) {
            int initiative = random.nextInt(20) + 1 + c.getDexterite();
            c.setInitiative(initiative);
        }

        for (int i = 0; i < combattants.size() - 1; i++) {
            for (int j = 0; j < combattants.size() - 1 - i; j++) {
                if (combattants.get(j).getInitiative() < combattants.get(j + 1).getInitiative()) {
                    Combattants temp = combattants.get(j);
                    combattants.set(j, combattants.get(j + 1));
                    combattants.set(j + 1, temp);
                }
            }
        }
    }

    public void seDeplacer(Combattants combattants) {
        int distance = combattants.getDexterite() / 3;
        System.out.println(combattants.getNom() + ", vous pouvez vous deplacer de " + distance + " cases.");
        // CALCULER A QUELS CASES IL PEUT ALLER ET LUI PROPOSER

    }

    public void attaquer(Combattants attaquant, Combattants cible) {
        System.out.println("=== ATTAQUE ===");

        if (attaquant.getType().equals("p")) {
            Personnage p = (Personnage) attaquant;

            if (p.getArmeEquipee() == null) {
                System.out.println(p.getNom() + " n'a pas d'arme équipée et ne peut pas attaquer !");
                return;
            }

            int jetAttaque = random.nextInt(20) + 1; // 1d20
            int bonus = p.getArmeEquipee().estDistance() ? p.getDexterite() : p.getForce();
            int totalAttaque = jetAttaque + bonus;

            System.out.println(p.getNom() + " attaqye " + cible.getNom() + " avec " + p.getArmeEquipee().getNom());
            System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

            if (totalAttaque >= cible.getClasseArmure()) {
                int degats = p.getArmeEquipee().calculerDegats();
                cible.subirDegats(degats);
                System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degats + " PV.");
            }
            else {
                System.out.println(p.getNom() + " rate son attaque.");
            }
        }

        else {
            Monstre m = (Monstre) attaquant;

            int jetAttaque = random.nextInt(20) + 1;
            int bonus = (m.getPorteeAttaque() > 1) ? m.getDexterite() : m.getForce();
            int totalAttaque = jetAttaque + bonus;

            System.out.println(m.getNom() + " attaque " + cible.getNom());
            System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

            if (totalAttaque >= cible.getClasseArmure()) {
                int degats = m.getDegatsAttaque();
                cible.subirDegats(degats);
                System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degats + " PV.");
            } else {
                System.out.println(m.getNom() + " rate son attaque.");
            }

        }

    }

    public void ramasserEquipement(Personnage personnage, Equipement equipement) {
        if (equipement != null) {
            // A IMPLEMENTER
            System.out.println(personnage.getNom() + " a ramassé : " + equipement.getNom());
        }
        else {
            System.out.println("Aucun équipement à ramasser ici.");
        }
    }

    public void equiper(Personnage personnage) {
        // A IMPLEMENTER
        System.out.println(personnage.getNom() + " a équipé un nouvel équipement.");
    }

    public ArrayList<Combattants> getCombattants() {
        return combattants;
    }

    public Combattants getCombattantActuel() {
        return combattants.get(indexActuel);
    }

    public void passerAuProchainTour() {
        indexActuel = (indexActuel + 1) % combattants.size();
    }
}

