package affichage;

import jeu.Donjon;
import jeu.carte.Carte;

import java.util.Scanner;

public class AfficherObstacle {
    private final Scanner m_scanner;
    private final Donjon m_donjon;
    private final Carte m_carte;

    public AfficherObstacle(Scanner scanner, Donjon donjon, Carte carte) {
        this.m_scanner = scanner;
        this.m_donjon = donjon;
        this.m_carte = carte;
    }

    public void affichePlacerObstacle() {
        while (true) {
            int h = demanderCoordonnee("hauteur", m_carte.getHauteur());
            int l = demanderCoordonnee("largeur", m_carte.getLargeur());
            if (!m_carte.placerObstacle(h, l)) {
                System.out.println("La case est déjà occupée, veuillez choisir une autre position.");
                continue;
            }
            System.out.print("Voulez-vous placer un autre obstacle ? (o/n) : ");
            String reponse = m_scanner.next().trim().toLowerCase();
            if (!reponse.equals("o")) break;
        }
    }

    private int demanderCoordonnee(String type, int max) {
        while (true) {
            try {
                System.out.println("Où souhaitez-vous placer l'obstacle sur la " + type + " (1 à " + max + ") ?");
                int valeur = m_scanner.nextInt() - 1;
                if (valeur >= 0 && valeur < max) {
                    return valeur;
                }
                System.out.println("Veuillez entrer une " + type + " comprise entre 1 et " + max + ".");
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide.");
                m_scanner.nextLine();
            }
        }
    }
}
