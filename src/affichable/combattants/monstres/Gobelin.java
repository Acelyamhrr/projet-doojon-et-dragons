package affichable.combattants.monstres;

public class Gobelin extends Monstre {
    public Gobelin(String nom) {
        super(nom,"Gobelin", 1, 6, 15, 5, 2, 6, 12, 3);
    }

     @Override
    public String getAffichage() {
        return "\u001B[31m G \u001B[0m"; // code ascii du rouge
    }


}