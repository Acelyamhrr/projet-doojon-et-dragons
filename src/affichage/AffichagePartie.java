package affichage;

import affichable.Affichable;
import affichable.combattants.Combattants;
import affichable.combattants.monstres.Monstre;
import affichable.combattants.personnages.Personnage;
import affichable.equipements.Arme;
import affichable.equipements.Equipement;
import jeu.Des;
import jeu.Donjon;
import jeu.GestionTour;
import jeu.carte.Carte;
import jeu.carte.Case;

import java.util.ArrayList;
import java.util.Scanner;

public class AffichagePartie {
    private final Scanner m_scanner;
    private final Donjon m_donjon;
    private final Carte m_carte;
    private final ArrayList<Personnage> m_personnages;
    private final ArrayList<Monstre> m_monstres;
    private boolean m_herosGagnent;

    public AffichagePartie(Scanner scanner, Donjon donjon, Carte carte,
                           ArrayList<Personnage> personnages, ArrayList<Monstre> monstres) {
        this.m_scanner = scanner;
        this.m_donjon = donjon;
        this.m_carte = carte;
        this.m_personnages = personnages;
        this.m_monstres = monstres;
    }

    public void demarrerPartie() {
        ArrayList<Combattants> tous = new ArrayList<>();
        tous.addAll(m_personnages);
        tous.addAll(m_monstres);
        GestionTour gestionTour = new GestionTour(tous, m_carte);
        afficherDetails();

        System.out.println("\n=== Début du tour ===");
        m_donjon.afficher();

        while (!verifierFinPartie(gestionTour)) {
            Combattants combattant = gestionTour.getCombattantActuel();
            jouerTour(combattant, gestionTour);
        }

        System.out.println("=== Fin de la partie ===");
    }

    private void jouerTour(Combattants combattant, GestionTour gestionTour) {
        System.out.println("\n----------------------------------------");
        afficherTour(combattant);

        int actions = 3;
        boolean partieEnCours = true;

        while (actions > 0 && partieEnCours) {
            afficherMenu(actions, combattant);
            int choix = lireEntier("=>");
            boolean actionReussie = false;

            switch (choix) {
                case 1 -> {
                    ArrayList<int[]> casesAccessibles = gestionTour.getCasesAccessibles(combattant);
                    afficherCasesAccessibles(combattant, casesAccessibles);
                    int[] coord = demanderCoordonnees(casesAccessibles, gestionTour);
                    actionReussie = gererDeplacement(combattant, coord[0], coord[1], gestionTour);
                }
                case 2 -> {
                    Combattants cible = choisirCible(gestionTour, combattant, gestionTour.getCombattants());
                    if (cible != null) {
                        StringBuilder messages = new StringBuilder();
                        actionReussie = gestionTour.attaquer(combattant, cible, messages);
                        System.out.println(messages.toString());
                    }

                }

                case 3 -> {
                    if (combattant.getType().equals("p")) {
                        actionReussie=gererRamassageEquipement(gestionTour,(Personnage) combattant);
                    } else {
                        System.out.println("Monstre ne peut pas ramasser.");
                    }
                }
                case 4 -> {
                    if (combattant.getType().equals("p")) {
                        Personnage p = (Personnage) combattant;
                        System.out.println("Choisissez un équipement à équiper pour " + p.getNom() + ":");
                        int index = choisirIndex(p.getEquipements());
                        actionReussie = gestionTour.equiper(p, index);
                    } else {
                        System.out.println("Monstre ne peut pas s’équiper.");
                    }
                }
                case 5 -> voirContenuCase();
                case 6 -> afficherFiche(gestionTour.getCombattants());
                case 7 -> {
                    if (combattant.getType().equals("p")) {
                        Personnage perso = (Personnage) combattant;
                        if (perso.getRace().equals("Clerc") || perso.getRace().equals("Magicien")) {
                            // Lancer un sort
                            actionReussie = lancerSort(perso, gestionTour);
                        } else {
                            partieEnCours = false;
                        }
                    } else {
                        partieEnCours = false;
                    }
                }
                case 8 -> {
                    partieEnCours = false;
                }
                default -> System.out.println("Choix invalide.");
            }

            if (actionReussie) actions--;
            m_donjon.afficher();
        }
        ajouterCommentaire();
        deplacerEntite();
        demanderEtInfligerDegats(combattant, gestionTour);
        demanderObstacle();
        gestionTour.passerAuProchainTour();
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


    private void afficherTour(Combattants c) {
        System.out.println("\n--- Tour de : " + c.getNom() + " ---");
        System.out.println(c);
    }

    private int lireEntier(String message) {
        System.out.print(message);
        while (!m_scanner.hasNextInt()) {
            System.out.print("Nombre attendu : ");
            m_scanner.next();
        }
        int val = m_scanner.nextInt();
        m_scanner.nextLine();
        return val;
    }


    public void afficherCasesAccessibles(Combattants combattant, ArrayList<int[]> casesAccessibles) {
        System.out.println(combattant.getNom() + ", vous pouvez vous déplacer aux cases suivantes : ");
        for (int[] coords : casesAccessibles) {
            System.out.println("- Case disponible : " + coordonneesToString(coords[0], coords[1]));
        }
    }

    private String coordonneesToString(int ligne, int colonne) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ('A' + colonne));
        sb.append(ligne + 1);
        return sb.toString();
    }

    public boolean gererDeplacement(Combattants combattant, int ligne, int colonne, GestionTour gestion) {
        Case destination = m_carte.getCase(ligne, colonne);
        Affichable contenu = destination.getContenu();
        boolean veutEquiper = false;

        if (contenu != null && contenu.getType().equals("eq") && combattant.getType().equals("p")) {
            Equipement equipement = (Equipement) contenu;
            veutEquiper = demanderEquipement(equipement);  // interaction utilisateur
        }

        return gestion.seDeplacer(combattant, ligne, colonne, veutEquiper);
    }


    public boolean demanderEquipement(Equipement equipement) {
        System.out.println("La case contient un équipement : " + equipement.getAffichage());
        while (true) {
            try {
                System.out.print("Voulez-vous l'équiper ? (o/n) : ");
                String reponse = m_scanner.next();
                if (reponse.equalsIgnoreCase("o")) return true;
                if (reponse.equalsIgnoreCase("n")) return false;
                System.out.println("Veuillez répondre par 'o' ou 'n'.");
            } catch (Exception e) {
                System.out.println("Erreur de saisie.");
                m_scanner.nextLine();
            }
        }
    }

    private int[] demanderCoordonnees(ArrayList<int[]> casesAccessibles, GestionTour gest) {
        while (true) {
            try {
                System.out.print("Entrez la case de destination (ex : A7) : ");
                String saisie = m_scanner.next().trim().toUpperCase();
                m_scanner.nextLine();

                int[] coord = convertirSaisieEnCoordonnees(saisie);

                if (!gest.validerCoordonnees(coord[0], coord[1], casesAccessibles)) {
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

    private Combattants choisirCible(GestionTour gestion, Combattants attaquant, ArrayList<Combattants> tous) {
        System.out.println("Choisissez une cible à attaquer :");

        // recup portée d'attaque de l'attaquant
        int portee = gestion.calculerPortee(attaquant);

        // Liste des ennemis à portée
        ArrayList<Combattants> ennemis = new ArrayList<>();

        for (Combattants c : gestion.getCombattants()) {
            if (!c.equals(attaquant) && !c.estMort()) {
                // Vérification de la portée
                int dx = attaquant.get_x() - c.get_x();
                int dy = attaquant.get_y() - c.get_y();

                // on peut aller vers la gauche OU la droite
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
            System.out.println((i + 1) + ". " + e.getNom() + " (PV: " + e.get_pointsDeVie() + ", Pos: " + e.get_x() + "," + e.get_y() + ")");
        }

        int choix = lireEntier("=>");

        if (choix >= 1 && choix <= ennemis.size()) {
            return ennemis.get(choix - 1);
        } else {
            System.out.println("Choix invalide.");
            return null;
        }
    }

    public boolean gererRamassageEquipement(GestionTour gestionTour ,Personnage personnage) {
        int x = personnage.get_x();
        int y = personnage.get_y();
        Case c = m_carte.getCase(x, y);
        Affichable contenu = c.getContenu();
        boolean aRamasse = false;
        Equipement e = null;

        if (contenu != null && contenu.getType().equals("eq")) {
            e = (Equipement) contenu;
            aRamasse = gestionTour.ramasserEquipement(personnage, e);
        }

        if (aRamasse) {
            m_carte.viderCase(x, y);
            System.out.println(personnage.getNom() + " a ramassé : " + e.getNom());
        } else {
            System.out.println("Aucun équipement à ramasser ici.");
        }

        return aRamasse;
    }


    private int choisirIndex(ArrayList<?> liste) {
        for (int i = 0; i < liste.size(); i++) {
            System.out.println((i + 1) + ". " + liste.get(i));
        }

        System.out.print("Quel equipement voulez-vous equiper ? ");
        int index = lireEntier("Choix : ");
        return index - 1;
    }

    private boolean ramasserEquipement(Personnage perso, GestionTour gestionTour) {
        Case c = m_carte.getCase(perso.get_x(), perso.get_y());
        Affichable contenu = c.getContenu();
        Equipement e = (contenu instanceof Equipement) ? (Equipement) contenu : null;
        boolean ok = gestionTour.ramasserEquipement(perso, e);
        if (ok) m_carte.viderCase(perso.get_x(), perso.get_y());
        return ok;
    }

    private Boolean lancerSort(Personnage perso, GestionTour gestionTour) {
        String[] sorts = perso.getSortsDisponibles();

        System.out.println("Choisissez un sort à lancer :");
        for (int i = 0; i < sorts.length; i++) {
            System.out.println((i + 1) + ". " + sorts[i]);
        }
        System.out.print("Votre choix : ");
        int choix = lireEntier("=>");

        if (choix < 1 || choix > sorts.length) {
            System.out.println("Choix de sort invalide.");
            return false;
        }

        String sortChoisi = sorts[choix - 1];
        ArrayList<Combattants> ciblesPossibles = perso.getCiblesPourSort(sortChoisi, gestionTour.getCombattants());

        ArrayList<Combattants> cibles = demanderCibles(sortChoisi, ciblesPossibles);
        if (cibles == null) return false;

        Arme armeChoisie = null;
        if (sortChoisi.equals("ArmeMagique")) {
            Personnage cible = (Personnage) cibles.getFirst();
            armeChoisie = choisirArmeParmi(cible.getEquipements());
            if (armeChoisie == null) return false;
        }

        return gestionTour.traiterSort(sortChoisi, perso, cibles, armeChoisie);
    }


    private ArrayList<Combattants> demanderCibles(String sort, ArrayList<Combattants> possibles) {
        if (sort.equals("Guerison") || sort.equals("ArmeMagique")) {
            if (possibles.isEmpty()) {
                System.out.println("Aucune cible disponible.");
                return null;
            }

            System.out.println("Choisissez une cible :");
            for (int i = 0; i < possibles.size(); i++) {
                System.out.println((i + 1) + ". " + possibles.get(i).getNom());
            }

            int choix = lireEntier("=>");
            if (choix < 1 || choix > possibles.size()) return null;

            ArrayList<Combattants> list = new ArrayList<>();
            list.add(possibles.get(choix - 1));
            return list;
        }

        if (sort.equals("BoogieWoogie")) {
            if (possibles.size() < 2) {
                System.out.println("Pas assez de cibles !");
                return null;
            }

            System.out.println("Choisissez deux cibles :");
            for (int i = 0; i < possibles.size(); i++) {
                System.out.println((i + 1) + ". " + possibles.get(i).getNom());
            }
            int c1 = lireEntier("Cible 1 =>");
            int c2 = lireEntier("Cible 2 =>");

            if (c1 < 1 || c2 < 1 || c1 > possibles.size() || c2 > possibles.size() || c1 == c2) return null;

            ArrayList<Combattants> list = new ArrayList<>();
            list.add(possibles.get(c1 - 1));
            list.add(possibles.get(c2 - 1));
            return list;
        }

        return null;
    }

    private Arme choisirArmeParmi(ArrayList<Equipement> equipements) {
        ArrayList<Arme> armes = new ArrayList<>();
        for (Equipement e : equipements) {
            if (e.getType().equals("Arme")) {
                Arme arme = (Arme) e;
                armes.add(arme);
            }
        }

        if (armes.isEmpty()) {
            System.out.println("Aucune arme disponible.");
            return null;
        }

        System.out.println("Choisissez une arme :");
        for (int i = 0; i < armes.size(); i++) {
            System.out.println((i + 1) + ". " + armes.get(i).getNom());
        }

        int choix = lireEntier("=>");
        if (choix < 1 || choix > armes.size()) return null;

        return armes.get(choix - 1);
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

    private void afficherDetailsAffichable(Affichable a) {
        String type = a.getType();

        switch (type) {
            case "p" -> {
                Personnage p = (Personnage) a;
                System.out.println("Personnage : " + p.getNom() + " (PV restant : " + p.get_pointsDeVie() + ")");
            }
            case "m" -> {
                Monstre m = (Monstre) a;
                System.out.println(m.getType() + " : " + m.getNom() + " (PV restant : " + m.get_pointsDeVie() + ")");
            }
            case "eq" -> {
                Equipement eq = (Equipement) a;
                System.out.println("Équipement : " + eq.getTypeEquipement() + " - " + eq.getNom());
            }
            default -> System.out.println("Type inconnu : " + type);
        }
    }







    private void afficherFiche(ArrayList<Combattants> combattants) {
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

    private boolean verifierFinPartie(GestionTour gestionTour) {
        boolean vivantsP = false, vivantsM = false;

        for (Combattants c : gestionTour.getCombattants()) {
            if (!c.estMort()) {
                if (c.getType().equals("p")) vivantsP = true;
                else vivantsM = true;
            }
        }
        if (!vivantsP) {
            System.out.println("Tous les personnages sont morts !");
            m_herosGagnent = false; // Les personnages ont perdu
            return true;
        }
        if (!vivantsM) {
            System.out.println("Tous les monstres sont morts !");
            m_herosGagnent = true; // Les personnages ont gagné
            return true;
        }
        return false;
    }

    /**
     * pour savoir si ce sont les persos qui ont remportés la partie.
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

    private void ajouterCommentaire() {
        System.out.print("Souhaitez-vous ajouter un commentaire sur cette action ? (o/n) ");
        String reponse = m_scanner.nextLine().trim().toLowerCase();
        if (reponse.equals("o")) {
            System.out.print("Veuilez entrer votre commentaire : ");
            String commentaire = m_scanner.nextLine().trim();
            System.out.println("Commentaire enregistré : \"" + commentaire + "\"");
        }
    }

    private void deplacerEntite() {

        System.out.println("");
        System.out.println("Souhaitez vous déplacer une personnage o/n");
        String reponse = m_scanner.nextLine().trim().toLowerCase();
        if (reponse.equals("o")) {
            ArrayList<Combattants> tousLesCombattants = new ArrayList<>();
            tousLesCombattants.addAll(m_personnages);
            tousLesCombattants.addAll(m_monstres);
            GestionTour gestionTour = new GestionTour(tousLesCombattants, m_carte);

            Combattants combattant = choisirEntite();
            ArrayList<int[]> casesAccessibles = gestionTour.getCasesAccessibles(combattant);
            afficherCasesAccessibles(combattant, casesAccessibles);
            int[] coord = demanderCoordonnees(casesAccessibles, gestionTour);
            gererDeplacement(combattant, coord[0], coord[1], gestionTour);

        }

    }

    private Combattants choisirEntite() {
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

    public void demanderEtInfligerDegats(Combattants cible, GestionTour gestionTour) {
        System.out.println("Souhaitez-vous infliger des dégâts à " + cible.getNom() + " ? (o/n)");
        String reponse = m_scanner.nextLine().trim().toLowerCase();

        if (reponse.equals("o")) {
            while (true) {
                try {
                    System.out.print("Nombre de dés : ");
                    int nbDes = Integer.parseInt(m_scanner.nextLine());

                    System.out.print("Nombre de faces : ");
                    int nbFaces = Integer.parseInt(m_scanner.nextLine());

                    String notation = nbDes + "d" + nbFaces;
                    int degats = Des.lancer(notation);

                    StringBuilder messages = new StringBuilder();
                    gestionTour.infligerDegats(cible, degats, messages);

                    System.out.println(messages.toString());
                    break;

                } catch (Exception e) {
                    System.out.println("Erreur : entrez des nombres valides.");
                }
            }
        } else {
            System.out.println("Aucun dégât infligé.");
        }
    }

}
