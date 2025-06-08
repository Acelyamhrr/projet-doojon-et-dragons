package jeu;

import affichable.Affichable;
import affichable.combattants.Combattants;
import affichable.equipements.Arme;
import affichable.equipements.Equipement;
import affichable.combattants.monstres.Monstre;
import affichable.combattants.personnages.Personnage;
import affichable.sorts.ArmeMagique;
import affichable.sorts.BoogieWoogie;
import affichable.sorts.Guerison;
import jeu.carte.Carte;
import jeu.carte.Case;

import java.util.ArrayList;
import java.util.Random;

public class GestionTour {
    private ArrayList<Combattants> m_combattants;
    private int m_indexActuel;
    private Random m_random;
    private Carte m_carte;

    public GestionTour(ArrayList<Combattants> combattants, Carte carte) {
        this.m_combattants = combattants;
        this.m_random = new Random();
        this.m_indexActuel = 0;
        this.m_carte = carte;
        genererInitiative();
    }

    private void genererInitiative() {
        for (Combattants c : m_combattants) {
            c.genererInitiative(m_random);
        }
        trierParInitiative();
    }

    private void trierParInitiative() {
        for (int i = 0; i < m_combattants.size() - 1; i++) {
            for (int j = 0; j < m_combattants.size() - 1 - i; j++) {
                if (!m_combattants.get(j).estPrioritaireA(m_combattants.get(j + 1))) {
                    Combattants temp = m_combattants.get(j);
                    m_combattants.set(j, m_combattants.get(j + 1));
                    m_combattants.set(j + 1, temp);
                }
            }
        }
    }


    /**
     * Deplacement normal vers case vide
     */
    private void effectuerDeplacementSimple(Combattants combattant, int nouvelleX, int nouvelleY) {
        try {
            combattant.deplacerVers(m_carte, nouvelleX, nouvelleY);
            System.out.println(combattant.getNom() + " s'est déplacé en (" + (nouvelleX + 1) + ", " + (nouvelleY + 1) + ")");
        } catch (Exception e) {
            System.out.println("Erreur lors du déplacement simple : " + e.getMessage());
        }
    }

    public boolean seDeplacer(Combattants combattant, int ligne, int colonne, boolean veutEquiper) {
        combattant.seDeplacer(m_carte, ligne, colonne, veutEquiper);
        return true;
    }



    public boolean attaquer(Combattants attaquant, Combattants cible, StringBuilder messages) {
        // Vérifier si le personnage a une arme
        if (attaquant.getType().equals("p")) {
            Personnage p = (Personnage) attaquant;
            if (p.getArmeEquipee() == null) {
                messages.append(p.getNom()).append(" n'a pas d'arme équipée et ne peut pas attaquer !");
                return false;
            }
        }

        int jetAttaque = m_random.nextInt(20) + 1;
        int bonus = (attaquant.get_porteeAttaque() > 1) ? attaquant.get_dexterite() : attaquant.get_force();
        int totalAttaque = jetAttaque + bonus;
        int classeArmure = cible.get_classeArmure();

        messages.append(attaquant.getNom()).append(" attaque ").append(cible.getNom()).append("\n");
        messages.append("Jet d'attaque : ").append(jetAttaque).append(" + ").append(bonus).append(" = ").append(totalAttaque).append(" (CA cible : ").append(classeArmure).append(")\n");

        if (totalAttaque >= classeArmure) {
            int degats = (attaquant.getType().equals("p")) ?
                    ((Personnage) attaquant).getArmeEquipee().calculerDegats() :
                    attaquant.get_degatsAttaque();

            cible.subirDegats(degats);
            messages.append("L'attaque réussit !\n");
            messages.append(cible.getNom()).append(" perd ").append(degats).append(" pv.\n");

            if (cible.estMort()) {
                messages.append(cible.getNom()).append(" est mort !\n");
                retirerCombattant(cible);
                m_carte.viderCase(cible.get_x(), cible.get_y());
            }
            return true;
        } else {
            messages.append(attaquant.getNom()).append(" rate son attaque.\n");
            return true;
        }
    }

    public Boolean ramasserEquipement(Personnage personnage, Equipement equipement) {
        if (equipement != null) {
            personnage.ajouterEquipement(equipement);
            return true;
        }
        return false;
    }

    public Boolean equiper(Personnage personnage, int indexEquipement) {
        ArrayList<Equipement> equipements = personnage.getEquipements();
        if (indexEquipement >= 0 && indexEquipement < equipements.size()) {
            personnage.equiper(equipements.get(indexEquipement));
            return true;
        }
        return false;
    }

    public boolean traiterSort(String sort, Personnage lanceur, ArrayList<Combattants> cibles, Arme armeChoisie) {
        switch (sort) {
            case "Guerison" -> {
                new Guerison().lancer(lanceur, cibles);
                return true;
            }
            case "BoogieWoogie" -> {
                new BoogieWoogie(this).lancer(lanceur, cibles);
                return true;
            }
            case "ArmeMagique" -> {
                if (armeChoisie == null || cibles.isEmpty()) return false;
                new ArmeMagique(armeChoisie).lancer(lanceur, cibles);
                return true;
            }
            default -> {
                return false;
            }
        }
    }


    public ArrayList<Combattants> getCombattants() {
        return m_combattants;
    }

    public Combattants getCombattantActuel() {
        return m_combattants.get(m_indexActuel);
    }

    public void passerAuProchainTour() {
        m_indexActuel = (m_indexActuel + 1) % m_combattants.size();
    }

    public void retirerCombattant(Combattants c) {
        m_combattants.remove(c);
    }

    public void echangerPositions(Combattants c1, Combattants c2) {
        c1.echangerPositionAvec(c2, m_carte);
        System.out.println("Échange de positions entre " + c1.getNom() + " et " + c2.getNom());
    }

    /**
     * Vérifie si une coordonnée est valide
     */
    public boolean validerCoordonnees(int ligne, int colonne, ArrayList<int[]> casesAccessibles) {
        try {
            for (int[] coord : casesAccessibles) {
                if (coord[0] == ligne && coord[1] == colonne) {
                    return true;
                }
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors de la validation des coordonnées : " + e.getMessage());
        }
        return false;
    }

    public ArrayList<int[]> getCasesAccessibles(Combattants combattant) {
        ArrayList<int[]> casesAccessibles = new ArrayList<>();

        int distanceMax = combattant.get_vitesse() / 3;
        int x = combattant.get_x();
        int y = combattant.get_y();

        for (int dx = -distanceMax; dx <= distanceMax; dx++) {
            for (int dy = -distanceMax; dy <= distanceMax; dy++) {
                int nx = x + dx;
                int ny = y + dy;

                if (m_carte.dansLimites(nx, ny)) {
                    Case c = m_carte.getCase(nx, ny);
                    if (!c.estObstacle() && (c.getContenu() == null || c.getContenu().getType().equals("eq"))) {
                        casesAccessibles.add(new int[]{nx, ny});
                    }
                }
            }
        }
        return casesAccessibles;
    }



    public int calculerPortee(Combattants attaquant) {
        if (attaquant.getType().equals("p") && ((Personnage) attaquant).getArmeEquipee() != null) {
            return ((Personnage) attaquant).getArmeEquipee().getPortee();
        } else if (attaquant.getType().equals("m")) {
            return (attaquant).get_porteeAttaque();
        }
        return 1;   // par défaut
    }


    public boolean infligerDegats(Combattants cible, int degats, StringBuilder messages) {
        cible.subirDegats(degats);
        messages.append(cible.getNom()).append(" subit ").append(degats).append(" points de dégâts.\n");

        if (cible.estMort()) {
            messages.append(cible.getNom()).append(" est mort !\n");
            retirerCombattant(cible); // Retire de la liste
            m_carte.viderCase(cible.get_x(), cible.get_y()); // Retire de la carte
            return true;
        }



        return false;
    }



}
