package affichage;

import affichable.Affichable;
import affichable.combattants.Combattants;
import affichable.equipements.Arme;
import affichable.equipements.Equipement;
import affichable.combattants.personnages.Personnage;
import affichable.combattants.monstres.Monstre;
import affichable.sorts.ArmeMagique;
import affichable.sorts.BoogieWoogie;
import affichable.sorts.Guerison;
import affichable.sorts.Sort;
import jeu.Des;
import jeu.Donjon;
import jeu.GestionTour;
import jeu.carte.Carte;
import jeu.carte.Case;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Classe pour gerer la boucle de jeu (les parties)
 * Gère les tours des personnages et des monstres, les actions possibles, et l'affichage
 */
public class AffichagePartie {
    private Scanner m_scanner;
    private Donjon m_donjon;
    private Carte m_carte;
    private ArrayList<Personnage> m_personnages;
    private ArrayList<Monstre> m_monstres;

    public AffichagePartie(Scanner scanner, Donjon donjon, Carte carte, ArrayList<Personnage> personnages, ArrayList<Monstre> monstres) {
        this.m_scanner = scanner;
        this.m_donjon = donjon;
        this.m_carte = carte;
        this.m_personnages = personnages;
        this.m_monstres = monstres;
    }

    /**
     * Lance la partie, affiche le donjon et gère les tours jusqu'à la fin du donjon.
     */
    public void demarrerPartie() {
        ArrayList<Combattants> tousLesCombattants = new ArrayList<>();
        tousLesCombattants.addAll(m_personnages);
        tousLesCombattants.addAll(m_monstres);

        GestionTour gestionTour = new GestionTour(tousLesCombattants, m_carte, m_scanner);
        boolean partieEnCours = true;
        afficherDetails();
        System.out.println("\n=== Début du tour ===");
        m_donjon.afficher();

        while (partieEnCours) {
            Combattants combattant = gestionTour.getCombattantActuel();
            jouerTour(combattant, gestionTour);
            partieEnCours = !verifierFinPartie(gestionTour);
        }

        System.out.println("Fin de la partie");
    }

    /**
     * Gère les actions possibles pendant le tour d'un combattant.
     *
     * @param combattant  Le combattant jouant le tour.
     * @param gestionTour La classe de gestion des tours.
     */
    private void jouerTour(Combattants combattant, GestionTour gestionTour) {
        System.out.println("\n----------------------------------------");
        System.out.println("C'est au tour de : " + combattant.getNom());
        System.out.println(combattant);

        int actionsRestantes = 3;

        while (actionsRestantes > 0) {
            afficherMenu(actionsRestantes, combattant);
            int choix = lireEntier("=>");
            Boolean ok = false;
            switch (choix) {
                case 1 -> {
                    ok = gestionTour.seDeplacer(combattant);
                }
                case 2 -> {
                    Combattants cible = choisirCible(gestionTour, combattant, m_scanner);
                    if (cible != null) {
                        ok = gestionTour.attaquer(combattant, cible);
                    }
                }
                case 3 -> {
                    if (combattant.getType().equals("p")) {
                        ok = ramasserEquipement((Personnage) combattant, gestionTour);
                    } else {
                        System.out.println("Les monstres ne ramassent pas d’équipement.");
                    }
                }
                case 4 -> {
                    if (combattant.getType().equals("p")) {
                        ok = gestionTour.equiper((Personnage) combattant);
                    } else {
                        System.out.println("Les monstres ne s’équipent pas.");
                    }
                }
                case 5 -> {
                    voirContenuCase();
                }
                case 6 -> {
                    afficherFicheCombattant(gestionTour);
                }
                case 7 -> {
                    if (combattant.getType().equals("p")) {
                        Personnage perso = (Personnage) combattant;
                        if (perso.getRace().equals("Clerc") || perso.getRace().equals("Magicien")) {
                            // Lancer un sort
                            ok = lancerSort(perso, gestionTour);
                        } else {
                            gestionTour.passerAuProchainTour();
                        }
                    } else {
                        gestionTour.passerAuProchainTour();
                        return;
                    }
                }
                case 8 -> {
                    gestionTour.passerAuProchainTour();
                    return;
                }

                default -> {
                    System.out.println("Choix invalide.");
                }
            }
            if (ok) {
                System.out.println("Action réussie !");
                actionsRestantes--;
            }
            m_donjon.afficher();
        }
        ajouterCommentaire();
        deplacerEntité();
        infligerDegats(combattant);
        demanderObstacle();
        gestionTour.passerAuProchainTour();
    }

    /**
     * Lancer un sort
     */
    private Boolean lancerSort(Personnage perso, GestionTour gestionTour) {
        Boolean ok = false;

        System.out.println("Liste des sorts disponibles :");

        String[] sortDispo;
        String classe = perso.getRace().trim();
        if (classe.equalsIgnoreCase("Clerc")) {
            sortDispo = new String[]{"Guerison"};
        } else if (classe.equalsIgnoreCase("Magicien")) {
            sortDispo = new String[]{"Guerison", "BoogieWoogie", "ArmeMagique"};
        }
        else {
            sortDispo = new String[]{};
        }

        System.out.println("Choisissez un sort à lancer :");
        for (int i = 0; i < sortDispo.length; i++) {
            System.out.println((i + 1) + ". " + sortDispo[i]);
        }
        System.out.print("Votre choix : ");

        int choix;
        try {
            choix = m_scanner.nextInt();
            m_scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Entrée invalide, veuillez entrer un nombre.");
            m_scanner.nextLine();
            return ok;
        }

        if (choix < 1 || choix > sortDispo.length) {
            System.out.println("Choix de sort invalide.");
            return ok;
        }

        String sortChoisi = sortDispo[choix - 1];
        System.out.println("Vous lancez le sort : " + sortChoisi);

        switch (sortChoisi) {
            case "Guerison" -> {
                System.out.println("Choisissez une cible à soigner :");

                ArrayList<Combattants> cibles = new ArrayList<>();
                for (Combattants c : gestionTour.getCombattants()) {
                    if (c.getType().equals("p") && !c.estMort()) cibles.add(c);
                }
                if (cibles.isEmpty()) {
                    System.out.println("Aucune cible disponible !");
                    return ok;
                }
                for (int i = 0; i < cibles.size(); i++) {
                    System.out.println((i + 1) + ". " + cibles.get(i).getNom() + " (PV: " + cibles.get(i).getM_pointsDeVie() + ")");
                }
                int choixPerso = lireEntier("=>");
                if (choixPerso < 1 || choixPerso > cibles.size()) {
                    System.out.println("Choix invalide.");
                    return ok;
                }
                ArrayList<Combattants> cible = new ArrayList<>();
                cible.add(cibles.get(choixPerso - 1));
                new Guerison().lancer(perso, cible);
                ok = true;
            }

            case "BoogieWoogie" -> {
                System.out.println("Choisissez deux cibles à échanger :");

                ArrayList<Combattants> vivants = new ArrayList<>();
                for (Combattants c : gestionTour.getCombattants()) {
                    if (!c.estMort()) vivants.add(c);
                }
                if (vivants.size() < 2) {
                    System.out.println("Pas assez de cibles !");
                    return ok;
                }
                for (int i = 0; i < vivants.size(); i++) {
                    System.out.println((i + 1) + ". " + vivants.get(i).getNom());
                }
                int choix1 = lireEntier("Cible 1 =>");
                int choix2 = lireEntier("Cible 2 =>");
                if (choix1 < 1 || choix1 > vivants.size() || choix2 < 1 || choix2 > vivants.size() || choix1 == choix2) {
                    System.out.println("Deux cibles distinctes sont nécessaires.");
                    return ok;
                }
                ArrayList<Combattants> cibles = new ArrayList<>();
                cibles.add(vivants.get(choix1 - 1));
                cibles.add(vivants.get(choix2 - 1));
                new BoogieWoogie(gestionTour).lancer(perso, cibles);
                ok = true;
            }

            case "ArmeMagique" -> {
                System.out.println("Choisissez un personnage cible pour Arme Magique :");

                ArrayList<Combattants> persos = new ArrayList<>();
                for (Combattants c : gestionTour.getCombattants()) {
                    if (c.getType().equals("p") && !c.estMort()) persos.add(c);
                }
                if (persos.isEmpty()) {
                    System.out.println("Aucune cible disponible !");
                    return ok;
                }
                for (int i = 0; i < persos.size(); i++) {
                    System.out.println((i + 1) + ". " + persos.get(i).getNom());
                }
                int choixArmeMag = lireEntier("=>");
                if (choixArmeMag < 1 || choixArmeMag > persos.size()) {
                    System.out.println("Choix invalide.");
                    return ok;
                }
                Personnage cible = (Personnage) persos.get(choixArmeMag - 1);

                ArrayList<Equipement> armesPossedees = new ArrayList<>();
                for (Equipement eq : cible.getEquipements()) {
                    if (eq.getTypeEquipement().equals("Arme")) {
                        armesPossedees.add(eq);
                    }
                }

                if (armesPossedees.isEmpty()) {
                    System.out.println(cible.getNom() + " ne possède aucune arme pour ce sort.");
                    break;
                }

                System.out.println("Choisissez une arme parmi :");
                for (int i = 0; i < armesPossedees.size(); i++) {
                    System.out.println((i + 1) + " - " + armesPossedees.get(i).getNom());
                }

                int choixArme;
                try {
                    choixArme = m_scanner.nextInt() - 1;
                    m_scanner.nextLine();
                } catch (Exception e) {
                    System.out.println("Entrée invalide, veuillez entrer un nombre.");
                    m_scanner.nextLine();
                    break;
                }

                if (choixArme < 0 || choixArme >= armesPossedees.size()) {
                    System.out.println("Choix d'arme invalide.");
                    break;
                }

                Arme armeChoisie = (Arme) armesPossedees.get(choixArme);

                Sort armeMagique = new ArmeMagique(armeChoisie);
                ArrayList<Combattants> cibleList = new ArrayList<>();
                cibleList.add(cible);
                armeMagique.lancer(perso, cibleList);
                ok = true;
            }
        }
        return ok;
    }


    /**
     * Gerer les erreurs lors des lectures des entiers
     *
     * @param message
     * @return
     */
    private int lireEntier(String message) {
        while (true) {
            try {
                System.out.print(message);
                return m_scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre entier.");
                m_scanner.nextLine();
            }
        }
    }


    /**
     * Affiche le menu des actions dispo pour le joueur.
     *
     * @param actions Nombre d'actions qui reste pour le joueur.
     */
    private void afficherMenu(int actions, Combattants combattant) {
        System.out.println("Actions restantes : " + actions);
        System.out.println("1. Se déplacer");
        System.out.println("2. Attaquer");
        System.out.println("3. Ramasser un équipement");
        System.out.println("4. S'équiper");
        System.out.println("5. Voir le contenu d'une case (vos actions restantes ne seront pas décrémentées)");
        System.out.println("6. Afficher la fiche d'un combattant (ne consomme pas d'actions");
        if (combattant.getType().equals("p")) {
            Personnage personnage = (Personnage) combattant;
            if (personnage.getRace().equals("Clerc") || personnage.getRace().equals("Magicien")) {
                System.out.println("7. Lancer un sort");
                System.out.println("8. Fin du tour");
            } else {
                System.out.println("7. Fin du tour");
            }
        } else {
            System.out.println("7. Fin du tour");
        }

    }

    /**
     * Permet à un perso de ramasser un équipement présent sur sa case.
     *
     * @param perso       Le perso actif
     * @param gestionTour Gestion du tour
     */
    private Boolean ramasserEquipement(Personnage perso, GestionTour gestionTour) {
        int x = perso.getM_x();
        int y = perso.getM_y();
        Case c = m_carte.getCase(x, y);
        Affichable contenu = c.getContenu();
        Boolean ok = false;

        if (contenu != null && contenu.getType().equals("eq")) {
            Equipement e = (Equipement) contenu;
            ok = gestionTour.ramasserEquipement(perso, e);
            m_carte.viderCase(x, y);
        } else {
            gestionTour.ramasserEquipement(perso, null);
        }
        return ok;
    }

    /**
     * Affiche les ennemis à portée et permet de sélectionner une cible pour l'attaque
     *
     * @param gestionTour Gestion du tour
     * @param attaquant   Qui est en train d'attaquer
     * @param scanner
     * @return Cible choisie, ou null si pas de cible valide.
     */
    private Combattants choisirCible(GestionTour gestionTour, Combattants attaquant, Scanner scanner) {
        System.out.println("Choisissez une cible à attaquer :");

        // recup portée d'attaque de l'attaquant
        int portee = calculerPortee(attaquant);

        // Liste des ennemis à portée
        ArrayList<Combattants> ennemis = new ArrayList<>();

        for (Combattants c : gestionTour.getCombattants()) {
            if (!c.equals(attaquant) && !c.estMort()) {
                // Vérification de la portée
                int dx = attaquant.getM_x() - c.getM_x();
                int dy = attaquant.getM_y() - c.getM_y();

                // on peut aller vers la gauche et la droite
                if (dx < 0) {
                    dx = -dx;
                }
                if (dy < 0) {
                    dy = -dy;
                }

                // Vérification de la portée
                if (dx <= portee && dy <= portee) {
                    ennemis.add(c);
                }
            }
        }

        if (ennemis.isEmpty()) {
            System.out.println("Aucune cible disponible !");
            return null;
        }

        for (int i = 0; i < ennemis.size(); i++) {
            Combattants e = ennemis.get(i);
            System.out.println((i + 1) + ". " + e.getNom() + " (PV: " + e.getM_pointsDeVie() + ", Pos: " + e.getM_x() + "," + e.getM_y() + ")");
        }

        int choix = lireEntier("=>");

        if (choix >= 1 && choix <= ennemis.size()) {
            return ennemis.get(choix - 1);
        } else {
            System.out.println("Choix invalide.");
            return null;
        }
    }

    /**
     * Calcule la portée d'attaque du combattant par rapport aux types ...
     *
     * @param attaquant Celui qui attaque
     * @return Portee max de son attaque
     */
    private int calculerPortee(Combattants attaquant) {
        if (attaquant.getType().equals("p") && ((Personnage) attaquant).getArmeEquipee() != null) {
            return ((Personnage) attaquant).getArmeEquipee().getPortee();
        } else if (attaquant.getType().equals("m")) {
            return ((Monstre) attaquant).getM_porteeAttaque();
        }
        return 1;   // par défaut
    }

    /**
     * Vérifie si la partie est finis
     *
     * @param gestionTour Gestion de la partie
     * @return true si la partie est finis, sinon false.
     */
    private boolean verifierFinPartie(GestionTour gestionTour) {
        boolean personnagesVivants = false;
        boolean monstresVivants = false;

        for (Combattants c : gestionTour.getCombattants()) {

            if (!c.estMort()) {
                if (c.getType().equals("p")) {
                    personnagesVivants = true;
                } else {
                    monstresVivants = true;
                }
            }
        }

        if (!personnagesVivants) {
            System.out.println("Tous les personnages sont morts. Partie perdue !");
            return true;
        }

        if (!monstresVivants) {
            System.out.println("Tous les monstres sont morts. Partie gagnée !");
            return true;
        }

        return false;
    }

    /**
     * Affiche le contenu visible ET non-visible d'une case donnée en param
     * NE CONSOMME PAS D4ACTIONS
     */
    private void voirContenuCase() {
        int x, y;

        while (true) {
            x = lireEntier("Entrez la ligne : ");
            y = lireEntier("Entrez la colonne : ");

            if (m_carte.dansLimites(x, y)) {
                break;
            }
            System.out.println("COORDONNÉES HORS LIMITES. Veuillez réessayer.");
        }

        Case c = m_carte.getCase(x - 1, y - 1);
        System.out.println("Contenu de la case (" + x + "," + y + ") :");


        boolean vide = true;

        Affichable contenu = c.getContenu();
        if (c.getContenu() != null) {
            afficherDetailsAffichable(contenu);
            vide = false;
        }

        Affichable contenuInvisible = c.getNonVisible();
        if (contenuInvisible != null) {
            afficherDetailsAffichable(contenuInvisible);
            vide = false;
        }
        if (vide) {
            System.out.println("La case est vide.");
        }
    }

    /**
     * pour savoir si ce sont les persos qui ont remportés la partie.
     *
     * @return true si victoire des personnages, false sinon.
     */
    public boolean getGagnant() {
        boolean personnagesVivants = false;
        boolean monstresVivants = false;
        for (Personnage p : m_personnages) {
            if (!p.estMort()) {
                personnagesVivants = true;
            }
        }
        for (Monstre m : m_monstres) {
            if (!m.estMort()) {
                monstresVivants = true;
            }
        }
        // Victoire des personnages si au moins 1 personnage vivant et 0 monstre vivant
        return personnagesVivants && !monstresVivants;
    }

    /**
     * Afficher la fiche d'un perso au choix
     */
    private void afficherFicheCombattant(GestionTour gestionTour) {
        ArrayList<Combattants> combattants = gestionTour.getCombattants();

        while (true) {
            try {
                System.out.println("\n--- Liste des combattants ---");
                for (int i = 0; i < combattants.size(); i++) {
                    Combattants c = combattants.get(i);
                    String type = c.getType().equals("p") ? "Personnage" : "Monstre";
                    System.out.println((i + 1) + ". " + type + " - " + c.getNom());
                }

                int choix = lireEntier("Choisissez un combattant (ou 0 pour annuler) : ");

                if (choix == 0) {
                    System.out.println("Retour au menu.");
                    return;
                }

                if (choix >= 1 && choix <= combattants.size()) {
                    Combattants choisi = combattants.get(choix - 1);
                    System.out.println("\n--- Fiche du combattant ---");
                    System.out.println(choisi.toString());
                    return;
                } else {
                    System.out.println("Choix invalide. Veuillez entrer un numéro entre 1 et " + combattants.size() + ".");
                }
            } catch (Exception e) {
                System.out.println("Entrée invalide. Veuillez entrer un numéro valide.");
                m_scanner.nextLine();
            }
        }

    }

    private void afficherDetails() {
        System.out.println("\n--------------------------- Liste des details de la map ---------------------------");
        System.out.println("# = arme");
        System.out.println("@ = armure");
        System.out.println("Lettre rouge = Monstre (D pour dragon / G pour gobelin)");
        System.out.println("[ ] pour les obstacles");
        System.out.println("Les personnages sont représentés par les 3 première lettres de leur nom");
        System.out.println("\n-----------------------------------------------------------------------------------");

    }

    private void afficherDetailsAffichable(Affichable a) {
        String type = a.getType();

        switch (type) {
            case "p" -> {
                Personnage p = (Personnage) a;
                System.out.println("Personnage : " + p.getNom() + " (PV restant : " + p.getM_pointsDeVie() + ")");
            }
            case "m" -> {
                Monstre m = (Monstre) a;
                System.out.println(m.getType() + " : " + m.getNom() + " (PV restant : " + m.getM_pointsDeVie() + ")");
            }
            case "eq" -> {
                Equipement eq = (Equipement) a;
                System.out.println("Équipement : " + eq.getTypeEquipement() + " - " + eq.getNom());
            }
            default -> System.out.println("Type inconnu : " + type);
        }
    }

    private void ajouterCommentaire() {
        System.out.print("Souhaitez-vous ajouter un commentaire sur cette action ? (o/n) ");
        String reponse = m_scanner.nextLine().trim().toLowerCase();
        if (reponse.equals("o")) {
            System.out.print("Veuilez entrer votre commentaire : ");
            String commentaire = m_scanner.nextLine().trim();
            System.out.println("Commentaire enregistré : \"" + commentaire + "\"");
        }
    }

    private void deplacerEntité() {

        System.out.println("");
        System.out.println("Souhaitez vous déplacer une personnage o/n");
        String reponse = m_scanner.nextLine().trim().toLowerCase();
        if (reponse.equals("o")) {
            ArrayList<Combattants> tousLesCombattants = new ArrayList<>();
            tousLesCombattants.addAll(m_personnages);
            tousLesCombattants.addAll(m_monstres);
            GestionTour gestionTour = new GestionTour(tousLesCombattants, m_carte, m_scanner);

            gestionTour.seDeplacer(choisirEntité());

        }

    }

    private Combattants choisirEntité() {
        ArrayList<Combattants> tousLesCombattants = new ArrayList<>();
        tousLesCombattants.addAll(m_personnages);
        tousLesCombattants.addAll(m_monstres);

        Scanner scanner = new Scanner(System.in);
        // Affichage de tous les combattants
        for (int i = 0; i < tousLesCombattants.size(); i++) {
            System.out.println((i + 1) + ". " + tousLesCombattants.get(i).getNom());
        }

        System.out.print("Choisissez un combattant (1-" + tousLesCombattants.size() + ") : ");
        int choix = -1;

        while (choix < 1 || choix > tousLesCombattants.size()) {
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                if (choix < 1 || choix > tousLesCombattants.size()) {
                    System.out.print("Choix invalide. Réessayez : ");
                }
            } else {
                scanner.next();
                System.out.print("Veuillez entrer un nombre : ");
            }
        }
        return tousLesCombattants.get(choix - 1);
    }

    private void demanderObstacle() {
        System.out.println("Souhaitez vous placer un obstacle ? (o/n) ");
        String reponse = m_scanner.nextLine().trim().toLowerCase();
        if (reponse.equals("o")) {
            AfficherObstacle afficherObstacle = new AfficherObstacle(m_scanner, m_donjon, m_carte);
            afficherObstacle.affichePlacerObstacle();
        }
    }

    private void infligerDegats(Combattants combattants) {
        System.out.println("Souhaitez-vous infliger des dégâts à : " + combattants.getNom() + " ? (o/n)");
        String reponse = m_scanner.nextLine().trim().toLowerCase();
        if (reponse.equals("o")) {
            while (true) {
                try {
                    System.out.print("Entrez le nombre de dés : ");
                    int nbDes = Integer.parseInt(m_scanner.nextLine());

                    System.out.print("Entrez le nombre de faces : ");
                    int nbFaces = Integer.parseInt(m_scanner.nextLine());

                    String notation = nbDes + "d" + nbFaces;
                    int degats = Des.lancer(notation);

                    System.out.println("Vous infligez " + degats + " dégâts à " + combattants.getNom() + " !");
                    combattants.subirDegats(degats);
                    break;

                } catch (Exception e) {
                    System.out.println("Erreur : veuillez entrer uniquement des nombres valides.");
                }
            }
        } else {
            System.out.println("Aucun dégât infligé à " + combattants.getNom() + ".");
        }
    }


    // TO DO
    // faire en sorte que les actions restabtes soient décrémentées que si l'action est réussie.
    // décomposer lancerSort
    // revoir les classes. Classe affichage ne doit pas faire autre chose que l'affichage.
}