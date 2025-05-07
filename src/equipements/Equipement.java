package equipements;

public abstract class Equipement {
    private String nom;
    private int bonusAttaque;   // pour armes
    private int bonusDefense;   // pour armures

    public Equipement(String nom, int bonusAttaque, int bonusDefense) {
        this.nom = nom;
        this.bonusAttaque = bonusAttaque;
        this.bonusDefense = bonusDefense;
    }

    public String getNom() {
        return nom;
    }

    public int getBonusAttaque() {
        return bonusAttaque;
    }

    public int getBonusDefense() {
        return bonusDefense;
    }

    @Override
    public String toString() {
        return nom + " (Attaque: " + bonusAttaque + ", Défense: " + bonusDefense + ")";
    }


}
