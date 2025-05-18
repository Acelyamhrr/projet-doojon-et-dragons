package affichage;

import java.util.Scanner;
import donjon.Donjon;

public class AffichageCarte {
    private final Scanner m_scanner;

    public AffichageCarte(Scanner scanner) {
        this.m_scanner = scanner;
    }

    ;

    public Donjon afficherMap() {
        int h = 0, l = 0;
        System.out.println("=== Création du Donjon ===");
        boolean tailleHauteur = false;
        boolean tailleLargeur = false;

        while (!tailleHauteur) {
            try {
                System.out.print("Hauteur du donjon (entre 15 et 25) : ");
                h = m_scanner.nextInt();
                if (h < 15 || h > 25) {
                    System.out.println("Veuillez entrer une hauteur comprise entre 15 et 25.");
                    tailleHauteur = false;
                } else {
                    tailleHauteur = true;
                }
            } catch (Exception e) {
                System.out.println("Erreur : veuillez entrer un nombre entier valide.");
                m_scanner.nextLine();
            }
        }

        while (!tailleLargeur) {
            try {
                System.out.print("Largeur du donjon (entre 15 et 25) : ");
                l = m_scanner.nextInt();
                if (l < 15 || l > 25) {
                    System.out.println("Veuillez entrer une largeur comprise entre 15 et 25.");
                    tailleLargeur = false;
                } else {
                    tailleLargeur = true;
                }
            } catch (Exception e) {
                System.out.println("Erreur : veuillez entrer un nombre entier valide.");
                m_scanner.nextLine();
            }
        }

        return new Donjon(h, l);
    }

    public Boolean genereationAutomatique() {
        boolean continuer = true;
        try {
            System.out.println("Souhaitez-vous générer automatiquement le donjon ? (o/n)");
            String reponse = m_scanner.nextLine().trim().toLowerCase();
            continuer = reponse.equals("o");
            if (continuer) {
                return true;
            }
        } catch (Exception e) {
            System.out.println("Veuillez entrer une réponse valide (o/n).");
        }
        return false;
    }
}
