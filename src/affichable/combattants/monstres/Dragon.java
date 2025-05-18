package affichable.combattants.monstres;

public class Dragon extends Monstre {
    public Dragon(String nom) {
        super(nom, "Dragon", 3, 20, 50, 10, 15, 5, 18, 7);
    }

    @Override
    public String getAffichage() {
        return "\u001B[31m D \u001B[0m"; // code ascii du rouge
    }
}
