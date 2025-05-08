package equipements;

public class Armure extends Equipement {
    private final int classeArmure;
    private final boolean estLourde;

    public Armure(String nom) {
        super(nom);

        switch (nom.toLowerCase()) {
            case "armure d'écailles", "armure d'ecailles" -> {
                this.classeArmure = 9;
                this.estLourde = false;
            }
            case "demi-plate" -> {
                this.classeArmure = 10;
                this.estLourde = false;
            }
            case "cotte de mailles" -> {
                this.classeArmure = 11;
                this.estLourde = true;
            }
            case "harnois" -> {
                this.classeArmure = 12;
                this.estLourde = true;
            }
            default -> throw new IllegalArgumentException("Armure inconnue : " + nom);
        }
    }

    public int getClasseArmure() {
        return classeArmure;
    }

    public boolean estLourde() {
        return estLourde;
    }

    public int getMalusVitesse() {
        return estLourde ? 4 : 0;
    }

    @Override
    public String toString() {
        return super.getNom() + " (Classe armure : " + classeArmure + ", " + (estLourde ? "lourde" : "légère") + ")";
    }
}

