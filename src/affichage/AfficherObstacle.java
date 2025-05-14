package affichage;

import donjon.*;

import java.util.Scanner;

public class AfficherObstacle {
    private final Scanner scanner;
    private final Donjon donjon;
    private final Carte carte;
    public AfficherObstacle(Scanner scanner, Donjon donjon, Carte carte){
        this.scanner = scanner;
        this.donjon = donjon;
        this.carte = carte;
    }

    public void affichePlacerObstacle(){
        int h = 0;
        int l = 0;

        Boolean continuer = true;

        while(continuer){
            boolean tailleHauteur = false;
            boolean tailleLargeur = false;
            while(!tailleHauteur){
                try{
                    System.out.println("Ou souhaité vous placer l'obstacle sur la hauteur de la carte : 1 - " + carte.getHauteur());
                    h = scanner.nextInt() - 1;
                    if(h < 0 || h >= carte.getHauteur() ) {
                        System.out.println("Veuillez rentré une hauteur comprise entre 1 et " + carte.getHauteur());
                        tailleHauteur = false;
                    }else{tailleHauteur = true;}
                }catch (Exception e){
                    System.out.println("Veuillez entrer un nombre valide");
                    scanner.nextLine();
                }
            }
            while(!tailleLargeur){
                try{
                    System.out.println("Ou souhaité vous placer l'obstacle sur la largeur de la carte: 1 - " + carte.getLargeur());

                    l = scanner.nextInt() - 1;
                    if(l < 0 || l >= carte.getLargeur()) {
                        System.out.println("Veuillez rentré une largeur comprise entre 1 et " + carte.getLargeur());
                        tailleLargeur = false;
                    }else{tailleLargeur = true;}
                }catch (Exception e){
                    System.out.println("Veuillez entrer un nombre valide");
                    scanner.nextLine();
                }
            }
            if(!carte.placerObstacle(h,l)){
                System.out.println("La case ou vous souhaiter insérer l'obstacle est déjà occupé veuillez saisir une nouvelle location");
                tailleHauteur = false;
                tailleLargeur = false;
            }else{
                try{
                    System.out.println("Voulez vous placer un autre obstacle ? (o/n)");

                    String reponse = scanner.next().trim().toLowerCase();
                    continuer = reponse.equals("o");
                }catch (Exception e){
                    System.out.println("Veuillez entrer o ou n");
                }
            }
        }
    }
}
