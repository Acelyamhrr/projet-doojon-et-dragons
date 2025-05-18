package donjon;

import equipements.Equipement;
import jdk.jshell.spi.ExecutionControlProvider;
import monstres.Monstre;
import personnages.Personnage;

import java.lang.reflect.Array;
import java.util.Random;

import java.util.ArrayList;
import java.util.Scanner;

public class GestionTour {
    private ArrayList<Combattants> combattants;
    private int indexActuel;
    private Random random;
    private Scanner scanner;
    private Carte carte;

    /**
     * Constructeur pour initialiser la gestion des tours
     * @param combattants   liste de tous les combattants présents
     * @param carte Carte du donjon
     * @param scanner   saisie
     */
    public GestionTour(ArrayList<Combattants> combattants, Carte carte, Scanner scanner) {
        this.combattants = combattants;
        this.scanner = scanner;
        this.random = new Random();
        this.indexActuel = 0;
        this.carte = carte;

        // trier les combattants par initiative
        genererInitiative();
    }

    /**
     * Génère une initiative pour chaque combattant (1d20 + Dextérité)
     */
    // tri à bulle pour trier par initiative
    private void genererInitiative() {
        try {
            for (Combattants c : combattants) {
                int initiative = random.nextInt(20) + 1 + c.getDexterite();
                c.setInitiative(initiative);
            }

            trierParInitiative();
        }
        catch(Exception e) {
            System.out.println("Erreur lors de la génération de l'initiative : " + e.getMessage());
        }
    }

    private void trierParInitiative() {
        try {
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
            int x = combattant.getX();
            int y = combattant.getY();

            System.out.println(combattant.getNom() + ", vous pouvez vous déplacer jusqu’à " + distanceMax + " cases.");

            // Parcourir les cases dans le carré autour du combattant
            for (int dx = -distanceMax; dx <= distanceMax; dx++) {      // on parcourt le diamètre
                for (int dy = -distanceMax; dy <= distanceMax; dy++) {
                    int nx = x + dx;
                    int ny = y + dy;

                    // Vérifie qu'on reste dans la carte
                    if (carte.dansLimites(nx, ny)) {
                        Case c = carte.getCase(nx, ny);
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
                Personnage p = (Personnage) combattant;

                System.out.println("La case contient un équipement : " + equipement.getAffichage());


                String reponse = "";
                while (true) {
                    try {
                        System.out.print("Voulez-vous l'équiper ? (o/n) : ");
                        reponse = scanner.next();
                        if (reponse.equalsIgnoreCase("o") || reponse.equalsIgnoreCase("n")) {
                            break;
                        } else {
                            System.out.println("Veuillez répondre par 'o' ou 'n'.");
                        }
                    } catch (Exception e) {
                        System.out.println("Erreur de saisie.");
                        scanner.nextLine();
                    }
                }

                // On déplace le personnage quoi qu’il arrive
                carte.getCase(x, y).retirerCombattant();
                p.setPosition(ligne, colonne);
                carte.ajouterAffichable(p);

                if (reponse.equalsIgnoreCase("o")) {
                    p.ajouterEquipement(equipement);
                    p.equiper(equipement);
                    System.out.println(p.getNom() + " a équipé " + equipement.getNom());
                } else {
                    carte.ajouterAffichable(equipement);
                }

            } else {
                Monstre m = (Monstre) combattant;
                carte.getCase(x, y).retirerCombattant();
                m.setPosition(ligne, colonne);
                carte.ajouterAffichable(m);
                carte.ajouterAffichable(equipement);
                System.out.println("Seuls les personnages peuvent équiper des objets.");
            }
            System.out.println(combattant.getNom() + " s'est déplacé en (" + (ligne + 1) + ", " + (colonne + 1) + ")");
        }
        catch (Exception e) {
            System.out.println("Erreur lors du déplacement vers une case avec équipement : " + e.getMessage());
        }
    }

    /**
     * Deplacement normal vers case vide
     */
    private void effectuerDeplacementSimple(Combattants combattant, int x, int y, int ligne, int colonne) {
        try {
            carte.getCase(x, y).retirerCombattant();
            combattant.setPosition(ligne, colonne);
            carte.ajouterAffichable(combattant);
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
    public void seDeplacer(Combattants combattant) {
        try {
            int distanceMax = combattant.getVitesse() / 3;
            int x = combattant.getX();
            int y = combattant.getY();

            ArrayList<int[]> casesAccessibles = afficherCasesAccessibles(combattant, distanceMax);

            if (casesAccessibles.isEmpty()) {
                System.out.println("Aucune case accessible !");
                return;
            }

            int[] destination = demanderCoordonnees(casesAccessibles);
            int ligne = destination[0];
            int colonne = destination[1];

            Affichable contenu = carte.getCase(ligne, colonne).getContenu();
            if (contenu != null && contenu.getType().equals("eq")) {
                gererDeplacementVersCaseEquipement(combattant, x, y, ligne, colonne, (Equipement) contenu);
            } else {
                effectuerDeplacementSimple(combattant, x, y, ligne, colonne);
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors du déplacement : " + e.getMessage());
        }
    }

    private int[] demanderCoordonnees(ArrayList<int[]> casesAccssibles) {
        while (true) {
            try {
                System.out.print("Entrez la case de destination (ex : A7) : ");
                String saisie = scanner.next().trim().toUpperCase();
                scanner.nextLine();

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
    public void attaquer(Combattants attaquant, Combattants cible) {
        try {
            System.out.println("=== ATTAQUE ===");

            int jetAttaque = random.nextInt(20) + 1;
            int bonus = (attaquant.getPorteeAttaque() > 1) ? attaquant.getDexterite() : attaquant.getForce();
            int totalAttaque = jetAttaque + bonus;
            int classeArmure = 0;

            if (cible.getType().equals("p")) {
                Personnage p = (Personnage) cible;
                classeArmure = p.getClasseArmure();
            }
            else {
                cible.getClasseArmure();
            }

            System.out.println(attaquant.getNom() + " attaque " + cible.getNom());
            System.out.println("Jet d'attaque : " + jetAttaque + " + " + bonus + " = " + totalAttaque);

            int degat;

            if (attaquant.getType().equals("p")) {
                Personnage p = (Personnage) attaquant;

                if (p.getArmeEquipee() == null) {
                    System.out.println(p.getNom() + " n'a pas d'arme équipée et ne peut dont pas attaquer!");
                    return;
                }

                degat = p.getArmeEquipee().calculerDegats();
            }
            else {
                degat = attaquant.getDegatsAttaque();
            }

            if (totalAttaque >= classeArmure) {
                cible.subirDegats(degat);
                System.out.println("L'attaque réussit ! " + cible.getNom() + " perd " + degat + " pv.");

                if (cible.estMort()) {
                    retirerCombattant(cible);
                    carte.viderCase(cible.getX(), cible.getY());
                }
            }
            else {
                System.out.println(attaquant.getNom() + " rate son attaque.");
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors de l'attaque : " + e.getMessage());
        }
    }

    /**
     * ramasser un equipement
     * @param personnage
     * @param equipement
     */
    public void ramasserEquipement(Personnage personnage, Equipement equipement) {
        try {
            if (equipement != null) {
                personnage.ajouterEquipement(equipement);
                System.out.println(personnage.getNom() + " a ramassé : " + equipement.getNom());
            } else {
                System.out.println("Aucun équipement à ramasser ici.");
            }
        }
        catch (Exception e) {
            System.out.println("Erreur lors du ramassage d'équipement : " + e.getMessage());
        }
    }

    /**
     * equiper un equipement depuis l'inventaire
     * @param personnage
     */
    public void equiper(Personnage personnage) {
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
                    choix = scanner.nextInt();
                    scanner.nextLine(); // consomme retour ligne

                    if (choix >= 1 && choix <= equipements.size()) {
                        break;
                    } else {
                        System.out.println("Choix invalide. Veuillez entrer un numéro valide.");
                    }
                } catch (Exception e) {
                    System.out.println("Saisie invalide, veuillez entrer un nombre entier.");
                    scanner.nextLine();
                }
            }

            Equipement e = equipements.get(choix - 1);
            personnage.equiper(e);
            System.out.println(personnage.getNom() + " a équipé " + e.getNom());
            System.out.println("Nouvelle vitesse : " + personnage.getVitesse());
        }
        catch (Exception e) {
            System.out.println("Erreur lors de l'équipement : " + e.getMessage());
        }


    }

    public ArrayList<Combattants> getCombattants() {
        return combattants;
    }

    public Combattants getCombattantActuel() {
        try {
            return combattants.get(indexActuel);
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération du combattant actuel : " + e.getMessage());
            return null;
        }

    }

    public void passerAuProchainTour() {
        try {
            indexActuel = (indexActuel + 1) % combattants.size();
        } catch (Exception e) {
            System.out.println("Erreur lors du passage au prochain tour : " + e.getMessage());
        }

    }

    /**
     * Lorsqu'un perso est mort, il n'est plus dans la liste des combattants
     */
    public void retirerCombattant(Combattants c) {
        combattants.remove(c);
    }
}

