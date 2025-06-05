package affichable.combattants.personnages;

import affichable.combattants.Combattants;
import affichable.equipements.Arme;
import affichable.equipements.Armure;
import affichable.equipements.Equipement;
import jeu.carte.Carte;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public abstract class Personnage implements Combattants {
    private StringBuilder txtCaracteristiques = new StringBuilder();


    private String m_nom;
    private Race m_race;
    private int m_pointsDeVie;
    private int m_force;
    private int m_dexterite;
    private int m_vitesse;
    private int m_initiative;
    private ArrayList<Equipement> m_equipements;
    private Arme m_armeEquipee;
    private Armure m_armureEquipee;



    private int m_x, m_y;

    public Personnage(String nom, Race race, int pointsDeVie) {
        this.m_nom = nom;
        this.m_race = race;
        this.initialiserCaracteristiques();
        this.m_equipements = new ArrayList<>();
        this.m_pointsDeVie = pointsDeVie;
        equiperDeBase();
    }

    public void ajouterEquipement(Equipement equipement) {
        m_equipements.add(equipement);
    }

    // méthode pour intit les caractéristiques du pero
    public void initialiserCaracteristiques() {
        txtCaracteristiques.append("Calcul des caractéristiques :\n");

        Random rnd = new Random();
        //génération aléatoire d'une val de base (4d4 + 3 points + points par rapport aux races)
        int points = rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + rnd.nextInt(4) + 3;

        switch (m_race) {
            case HUMAIN -> {
                m_force = points + 2;
                m_dexterite = points + 2;
                m_vitesse = points + 2;
                m_initiative = points + 2;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 2 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 2 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 2 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 2 = ").append(m_initiative).append("\n");
            }

            case NAIN -> {
                m_force = points + 6;
                m_dexterite = points;
                m_vitesse = points;
                m_initiative = points;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 6 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 0 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 0 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 0 = ").append(m_initiative).append("\n\n");
            }

            case ELFE -> {
                m_force = points;
                m_dexterite = points + 6;
                m_vitesse = points;
                m_initiative = points;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 0 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 6 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 0 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 0 = ").append(m_initiative).append("\n\n");
            }

            case HALFELIN -> {
                m_force = points;
                m_dexterite = points + 4;
                m_vitesse = points + 2;
                m_initiative = points;

                txtCaracteristiques.append("  - Force : 4d4 + 3 + 0 = ").append(m_force).append("\n");
                txtCaracteristiques.append("  - Dextérité : 4d4 + 3 + 4 = ").append(m_dexterite).append("\n");
                txtCaracteristiques.append("  - Vitesse : 4d4 + 3 + 2 = ").append(m_vitesse).append("\n");
                txtCaracteristiques.append("  - Initiative : 4d4 + 3 + 0 = ").append(m_initiative).append("\n\n");
            }
        }
    }

    // pour afficher le perso
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== FICHE DU PERSONNAGE ===\n");
        sb.append("Nom     : ").append(m_nom).append("\n");
        sb.append("Race    : ").append(m_race).append("\n\n");

        sb.append(">>> Caractéristiques\n");
        sb.append(txtCaracteristiques).append("\n");

        sb.append(">>> Équipement\n");

        sb.append("• Armure : ");
        sb.append(m_armureEquipee != null ? m_armureEquipee : "aucune").append("\n");

        sb.append("• Arme   : ");
        sb.append(m_armeEquipee != null ? m_armeEquipee : "aucune").append("\n");

        sb.append("• Inventaire : ");
        boolean aAutresEquipements = false;
        for (Equipement e : m_equipements) {
            if (e != m_armeEquipee && e != m_armureEquipee) {
                if (!aAutresEquipements) {
                    sb.append("\n");
                    aAutresEquipements = true;
                }
                sb.append("   - [").append(e.getTypeEquipement()).append("] ").append(e).append("\n");
            }
        }
        if (!aAutresEquipements) {
            sb.append("aucun\n");
        }

        sb.append("============================\n");
        return sb.toString();
    }

    public abstract void equiperDeBase();

    public void equiper(Equipement e) {
        if ("Arme".equals(e.getTypeEquipement())) {
            // Si le personnage a déjà une arme équipée, on la remet dans l'inventaire
            if (m_armeEquipee != null) {
                m_equipements.add(m_armeEquipee);       // remet l'ancienne arme dans l'inventaire
                System.out.println(m_nom + " a remis son ancienne arme dans l'inventaire : " + m_armeEquipee.getNom());
            }

            // nouvelle arme
            m_armeEquipee = (Arme) e;
            System.out.println(m_nom + " équipe une nouvelle arme : " + e.getNom());

            // modificateur de vitesse
            m_vitesse -= m_armeEquipee.getModificateurVitesse(); // Diminue la vitesse en fonction de l'arme
            System.out.println("Modificateur de vitesse dû à l'arme : " + m_armeEquipee.getModificateurVitesse());

        }
        else if ("Armure".equals(e.getTypeEquipement())) {
            if (m_armureEquipee != null) {
                m_equipements.add(m_armureEquipee);
                System.out.println(m_nom + " a remis son ancienne armure dans l'inventaire : " + m_armureEquipee.getNom());
            }

            m_armureEquipee = (Armure) e;
            System.out.println(m_nom + " équipe une nouvelle armure : " + e.getNom());

            m_vitesse -= m_armureEquipee.getModificateurVitesse();
            System.out.println("Modificateur de vitesse dû à l'armure : " + m_armureEquipee.getModificateurVitesse());
        }
        else {
            System.out.println("Cet équipement n'est pas compatible.");
        }

    }


    @Override
    public String getAffichage() {
        if (m_nom == null || m_nom.length() < 3) {
            return m_nom != null ? m_nom.toUpperCase() : "";
        }
        return m_nom.substring(0, 3).toUpperCase();
    }

    @Override
    public boolean estMort() {
        if (m_pointsDeVie <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public int getM_x() {
        return m_x;
    }

    @Override
    public int getM_y() {
        return m_y;
    }

    public void setPosition(int x, int y) {
        this.m_x = x;
        this.m_y = y;
    }

    @Override
    public String getNom() {
        return m_nom;
    }

    @Override
    public int getM_force() {
        return m_force;
    }

    @Override
    public int getM_dexterite() {
        return m_dexterite;
    }

    @Override
    public int getM_classeArmure() {
        if (m_armureEquipee != null) {
            return m_armureEquipee.getClasseArmure();
        }
        return 0;
    }

    @Override
    public int getM_pointsDeVie() {
        return m_pointsDeVie;
    }

    @Override
    public int getM_porteeAttaque() {
        if (m_armeEquipee == null) {
            System.out.println(m_nom + " n'a pas d'arme équipée et ne peut pas attaquer !");
            return 0;
        }

        return m_armeEquipee.getPortee();
    }

    @Override
    public int getM_degatsAttaque() {
        if (m_armeEquipee == null) {
            System.out.println(m_nom + " n'a pas d'arme équipée et ne peut pas attaquer !");
            return 0;  // Si pas d'arme, pas d'attaque
        }
        String formule = m_armeEquipee.getDegats();
        String[] parts = formule.split("d");
        int nbDes = Integer.parseInt(parts[0]); // Nombre de dés
        int faces = Integer.parseInt(parts[1]); // Nombre de faces du dé

        int totalDegats = 0;
        Random rnd = new Random();

        // Lancer les dés
        for (int i = 0; i < nbDes; i++) {
            totalDegats += rnd.nextInt(faces) + 1;
        }

        return totalDegats;
    }

    @Override
    public void subirDegats(int degats) {
        m_pointsDeVie -= degats;
        if (m_pointsDeVie <= 0) {
            System.out.println(m_nom + " est **vaincu** !");
        }
        System.out.println(m_nom + " a subi " + degats + " points de dégâts.\nPoints de vie restants : " + m_pointsDeVie);
    }

    @Override
    public void setM_initiative(int m_initiative) {
        this.m_initiative = m_initiative;
    }

    @Override
    public int getM_initiative() {
        return m_initiative;
    }

    @Override
    public String getType() {
        return "p";
    }

    public Arme getArmeEquipee() {
        return m_armeEquipee;
    }

    @Override
    public int getM_vitesse() {
        return m_vitesse;
    }

    public ArrayList<Equipement> getEquipements() {
        return m_equipements;
    }

    public abstract String getRace();

    @Override
    public void setPv(int pv) {
        this.m_pointsDeVie += pv;
    }

    public void deplacerEtGererEquipement(Carte carte, int xDepart, int yDepart, int xArrivee, int yArrivee, Equipement equipement, Scanner scanner) {
        carte.getCase(xDepart, yDepart).retirerCombattant();
        setPosition(xArrivee, yArrivee);
        carte.ajouterAffichable(this);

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
        if (reponse.equalsIgnoreCase("o")) {
            ajouterEquipement(equipement);
            equiper(equipement);
            System.out.println(getNom() + " a équipé " + equipement.getNom());
        } else {
            carte.ajouterAffichable(equipement);
        }
    }

    public String[] getSortsDisponibles() {
        String classe = getRace().trim();
        if (classe.equals("Clerc")) {
            return new String[]{"Guerison"};
        }
        else if (classe.equals("Magicien")) {
            return new String[]{"Guerison", "BoogieWoogie", "ArmeMagique"};
        }
        return new String[]{};
    }

    public ArrayList<Combattants> getCiblesPourSort(String sort, ArrayList<Combattants> combattants) {
        ArrayList<Combattants> cibles = new ArrayList<>();

        switch (sort) {
            case "Guerison", "ArmeMagique" -> {
                for (Combattants c : combattants) {
                    if (c.getType().equals("p") && !c.estMort()) {
                        cibles.add(c);
                    }
                }
            }
            case "BoogieWoogie" -> {
                for (Combattants c : combattants) {
                    if (!c.estMort()) cibles.add(c);
                }
            }
        }
        return cibles;
    }


}
