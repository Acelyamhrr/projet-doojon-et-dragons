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

import java.util.Random;

import java.util.ArrayList;
import java.util.Scanner;

public class GestionTour {
    private ArrayList<Combattants> m_combattants;
    private int m_indexActuel;
    private Random m_random;
    private Scanner m_scanner;
    private Carte m_carte;

    /**
     * Constructeur pour initialiser la gestion des tours
     * @param combattants   liste de tous les combattants présents
     * @param carte Carte du donjon
     * @param scanner   saisie
     */
    public GestionTour(ArrayList<Combattants> combattants, Carte carte, Scanner scanner) {
        this.m_combattants = combattants;
        this.m_scanner = scanner;
        this.m_random = new Random();
        this.m_indexActuel = 0;
        this.m_carte = carte;

        // trier les combattants par initiative
        genererInitiative();
    }

    /**
     * Génère une initiative pour chaque combattant (1d20 + Dextérité)
     */
    // tri à bulle pour trier par initiative
    private void genererInitiative() {
        try {
            for (Combattants c : m_combattants) {
                int initiative = m_random.nextInt(20) + 1 + c.getM_dexterite();
                c.setM_initiative(initiative);
            }

            trierParInitiative();
        }
        catch(Exception e) {
            System.out.println("Erreur lors de la génération de l'initiative : " + e.getMessage());
        }
    }

    private void trierParInitiative() {
        try {
            for (int i = 0; i < m_combattants.size() - 1; i++) {
                for (int j = 0; j < m_combattants.size() - 1 - i; j++) {
                    if (m_combattants.get(j).getM_initiative() < m_combattants.get(j + 1).getM_initiative()) {
                        Combattants temp = m_combattants.get(j);
                        m_combattants.set(j, m_combattants.get(j + 1));
                        m_combattants.set(j + 1, temp);
                    }
                }
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors du tri par initiative : " + e.getMessage());
        }
    }

    /**
     * Affiche les cases accessibles
     */
    public ArrayList<int[]> afficherCasesAccessibles(Combattants combattant, int distanceMax) {
        ArrayList<int[]> casesAccessibles = new ArrayList<>();
        try {
            int x = combattant.getM_x();
            int y = combattant.getM_y();

            System.out.println(combattant.getNom() + ", vous pouvez vous déplacer jusqu’à " + distanceMax + " cases.");

            // Parcourir les cases dans le carré autour du combattant
            for (int dx = -distanceMax; dx <= distanceMax; dx++) {      // on parcourt le diamètre
                for (int dy = -distanceMax; dy <= distanceMax; dy++) {
                    int nx = x + dx;
                    int ny = y + dy;

                    // Vérifie qu'on reste dans la carte
                    if (m_carte.dansLimites(nx, ny)) {
                        Case c = m_carte.getCase(nx, ny);
                        if (!c.estObstacle() && (c.getContenu() == null || c.getContenu().getType().equals("eq"))) {
                            casesAccessibles.add(new int[]{nx, ny});
                            System.out.println("- Case disponible : " + coordonneesToString(nx, ny));
                        }
                    }
                }
            }
        }
        catch(Exception e ) {
            System.out.println("Erreur lors de l'affichage des cases accessibles : " + e.getMessage());
        }
        return casesAccessibles;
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

    /**
     * Gère le déplacement du c sur une case contenant un équipement
     */
    private void gererDeplacementVersCaseEquipement(Combattants combattant, int x, int y, int ligne, int colonne, Equipement equipement) {
        try {
            if (combattant.getType().equals("p")) {
                ((Personnage) combattant).deplacerEtGererEquipement(m_carte, x, y, ligne, colonne, equipement, m_scanner);
            } else {
                ((Monstre) combattant).deplacerAvecEquipement(m_carte, x, y, ligne, colonne, equipement);
            }
            System.out.println(combattant.getNom() + " s'est déplacé en (" + (ligne + 1) + ", " + (colonne + 1) + ")");
        } catch (Exception e) {
            System.out.println("Erreur lors du déplacement vers une case avec équipement : " + e.getMessage());
        }
    }

    /**
     * Deplacement normal vers case vide
     */
    private void effectuerDeplacementSimple(Combattants combattant, int x, int y, int ligne, int colonne) {
        try {
            m_carte.getCase(x, y).retirerCombattant();
            combattant.setPosition(ligne, colonne);
            m_carte.ajouterAffichable(combattant);
            System.out.println(combattant.getNom() + " s'est déplacé en (" + (ligne + 1) + ", " + (colonne + 1) + ")");
        }
        catch (Exception e) {
            System.out.println("Erreur lors du déplacement simple : " + e.getMessage());
        }
    }

    /**
     *
     * @param combattant
     */
    public Boolean seDeplacer(Combattants combattant) {
        Boolean ok = false;
        try {
            int distanceMax = combattant.getM_vitesse() / 3;
            int x = combattant.getM_x();
            int y = combattant.getM_y();

            ArrayList<int[]> casesAccessibles = afficherCasesAccessibles(combattant, distanceMax);

            if (casesAccessibles.isEmpty()) {
                System.out.println("Aucune case accessible !");
                return ok;
            }

            int[] destination = demanderCoordonnees(casesAccessibles);
            int ligne = destination[0];
            int colonne = destination[1];

            Affichable contenu = m_carte.getCase(ligne, colonne).getContenu();
            if (contenu != null && contenu.getType().equals("eq")) {
                gererDeplacementVersCaseEquipement(combattant, x, y, ligne, colonne, (Equipement) contenu);
            } else {
                effectuerDeplacementSimple(combattant, x, y, ligne, colonne);
            }
            ok = true;
        }
        catch (Exception e) {
            System.out.println("Erreur lors du déplacement : " + e.getMessage());
            ok = false;
        }
        return ok;
    }

    public void echangerPositions(Combattants c1, Combattants c2) {
        int x1 = c1.getM_x();
        int y1 = c1.getM_y();
        int x2 = c2.getM_x();
        int y2 = c2.getM_y();

        // Retirer les deux combattants de leurs cases
        m_carte.getCase(x1, y1).retirerCombattant();
        m_carte.getCase(x2, y2).retirerCombattant();

        // Échanger les positions
        c1.setPosition(x2, y2);
        c2.setPosition(x1, y1);

        // Réafficher les combattants aux nouvelles positions
        m_carte.ajouterAffichable(c1);
        m_carte.ajouterAffichable(c2);

        System.out.println("Échange de positions entre " + c1.getNom() + " et " + c2.getNom());
    }


    private int[] demanderCoordonnees(ArrayList<int[]> casesAccssibles) {
        while (true) {
            try {
                System.out.print("Entrez la case de destination (ex : A7) : ");
                String saisie = m_scanner.next().trim().toUpperCase();
                m_scanner.nextLine();

                int[] coord = convertirSaisieEnCoordonnees(saisie);

                if (!validerCoordonnees(coord[0], coord[1], casesAccssibles)) {
                    System.out.println("Coordonnées invalides. Veuillez réessayer.");
                } else {
                    return coord;
                }
            }
            catch (Exception e) {
                System.out.println("Erreur de saisie. Veuillez entrer une case valide.");
            }
        }
    }

    private String coordonneesToString(int ligne, int colonne) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ('A' + colonne));
        sb.append(ligne + 1);
        return sb.toString();
    }

    private int[] convertirSaisieEnCoordonnees(String saisie) {
        if (saisie.length() < 2) {
            throw new IllegalArgumentException("La saisie doit contenir une lettre et un chiffre, ex : A7");
        }
        char lettre = saisie.charAt(0);
        int colonne = lettre - 'A';

        if (colonne<0 || colonne > 25) {
            throw new IllegalArgumentException("Lettre invalide (A-Z uniquement)");
        }

        int ligne = 0;
        for (int i = 1; i<saisie.length(); i++) {
            char c = saisie.charAt(i);
            if (c<'0' || c > '9') {
                throw new IllegalArgumentException("Chiffre invalide (0-9 uniquement)");
            }
            ligne = ligne * 10 + (c - '0');     // convertir char num en entier
        }
        ligne -= 1; // On soustrait 1 pour passer de 1-10 à 0-9

        return new int[]{ligne, colonne};
    }

    /**
     * Attaque combattant vers cible
     * @param attaquant
     * @param cible
     */
    public Boolean attaquer(Combattants attaquant, Combattants cible) {
        Boolean ok = false;
        try {
            System.out.println("=== ATTAQUE ===");

            int jetAttaque = m_random.nextInt(20) + 1;
            int bonus = (attaquant.getM_porteeAttaque() > 1) ? attaquant.getM_dexterite() : attaquant.getM_force();
            int totalAttaque = jetAttaque + bonus;
            int classeArmure = 0;

            if (cible.getType().equals("p")) {
                Personnage p = (Personnage) cible;
                classeArmure = p.getM_classeArmure();
            }
            else {
                cible.getM_classeArmure();
            }

            System.out.println(attaquant.getNom() + " attaque " + cible.getNom());
            System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

            int degat;

            if (attaquant.getType().equals("p")) {
                Personnage p = (Personnage) attaquant;

                if (p.getArmeEquipee() == null) {
                    System.out.println(p.getNom() + " n'a pas d'arme équipée et ne peut dont pas attaquer!");
                    return ok;
                }

                degat = p.getArmeEquipee().calculerDegats();
            }
            else {
                degat = attaquant.getM_degatsAttaque();
            }

            if (totalAttaque >= classeArmure) {
                cible.subirDegats(degat);
                System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degat + " pv.");
                ok = true;

                if (cible.estMort()) {
                    retirerCombattant(cible);
                    m_carte.viderCase(cible.getM_x(), cible.getM_y());
                }
            }
            else {
                System.out.println(attaquant.getNom() + " rate son attaque.");
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors de l'attaque : " + e.getMessage());
        }
        return ok;
    }

    /**
     * ramasser un equipement
     * @param personnage
     * @param equipement
     */
    public Boolean ramasserEquipement(Personnage personnage, Equipement equipement) {
        Boolean ok = false;
        try {
            if (equipement != null) {
                personnage.ajouterEquipement(equipement);
                ok = true;
                System.out.println(personnage.getNom() + " a ramassé : " + equipement.getNom());
            } else {
                System.out.println("Aucun équipement à ramasser ici.");
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors du ramassage d'équipement : " + e.getMessage());
        }
        return ok;
    }

    /**
     * equiper un equipement depuis l'inventaire
     * @param personnage
     */
    public Boolean equiper(Personnage personnage) {
        Boolean ok = false;
        try {
            System.out.println("Choisissez un équipement à équiper pour " + personnage.getNom() + ":");

            ArrayList<Equipement> equipements = personnage.getEquipements();
            for (int i = 0; i < equipements.size(); i++) {
                System.out.println((i + 1) + ": " + equipements.get(i));
            }

            int choix = -1;
            while (true) {
                try {
                    System.out.print("Quel equipement voulez-vous equiper ? ");
                    choix = m_scanner.nextInt();
                    m_scanner.nextLine(); // consomme retour ligne

                    if (choix >= 1 && choix <= equipements.size()) {
                        break;
                    } else {
                        System.out.println("Choix invalide. Veuillez entrer un numéro valide.");
                    }
                } catch (Exception e) {
                    System.out.println("Saisie invalide, veuillez entrer un nombre entier.");
                    m_scanner.nextLine();
                }
            }

            Equipement e = equipements.get(choix - 1);
            personnage.equiper(e);
            System.out.println(personnage.getNom() + " a équipé " + e.getNom());
            System.out.println("Nouvelle vitesse : " + personnage.getM_vitesse());
            ok = true;
        }
        catch (Exception e) {
            System.out.println("Erreur lors de l'équipement : " + e.getMessage());
        }
        return ok;


    }

    public ArrayList<Combattants> getCombattants() {
        return m_combattants;
    }

    public Combattants getCombattantActuel() {
        try {
            return m_combattants.get(m_indexActuel);
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération du combattant actuel : " + e.getMessage());
            return null;
        }

    }

    public void passerAuProchainTour() {
        try {
            m_indexActuel = (m_indexActuel + 1) % m_combattants.size();
        } catch (Exception e) {
            System.out.println("Erreur lors du passage au prochain tour : " + e.getMessage());
        }

    }

    /**
     * Lorsqu'un perso est mort, il n'est plus dans la liste des combattants
     */
    public void retirerCombattant(Combattants c) {
        m_combattants.remove(c);
    }


    public boolean traiterSort(String sort, Personnage lanceur, int[] indicesCibles, Scanner scanner) {
        ArrayList<Combattants> cibles = lanceur.getCiblesPourSort(sort, getCombattants());

        if (sort.equals("Guerison")) {
            Combattants cible = cibles.get(indicesCibles[0]);
            ArrayList<Combattants> liste = new ArrayList<>();
            liste.add(cible);
            new Guerison().lancer(lanceur, liste);
            return true;
        }

        if (sort.equals("BoogieWoogie")) {
            Combattants c1 = cibles.get(indicesCibles[0]);
            Combattants c2 = cibles.get(indicesCibles[1]);
            ArrayList<Combattants> liste = new ArrayList<>();
            liste.add(c1);
            liste.add(c2);
            new BoogieWoogie(this).lancer(lanceur, liste);
            return true;
        }

        if (sort.equals("ArmeMagique")) {
            Personnage cible = (Personnage) cibles.get(indicesCibles[0]);
            ArrayList<Equipement> armes = new ArrayList<>();
            for (Equipement e : cible.getEquipements()) {
                if (e.getTypeEquipement().equals("Arme")) {
                    armes.add(e);
                }
            }

            if (armes.isEmpty()) {
                System.out.println(cible.getNom() + " ne possède aucune arme.");
                return false;
            }

            System.out.println("Choisissez une arme parmi :");
            for (int i = 0; i < armes.size(); i++) {
                System.out.println((i + 1) + ". " + armes.get(i).getNom());
            }

            int choixArme;
            try {
                choixArme = scanner.nextInt() - 1;
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Entrée invalide.");
                scanner.nextLine();
                return false;
            }

            if (choixArme < 0 || choixArme >= armes.size()) {
                System.out.println("Choix d'arme invalide.");
                return false;
            }

            Arme armeChoisie = (Arme) armes.get(choixArme);
            ArrayList<Combattants> liste = new ArrayList<>();
            liste.add(cible);
            new ArmeMagique(armeChoisie).lancer(lanceur, liste);
            return true;
        }

        return false;
    }

}

