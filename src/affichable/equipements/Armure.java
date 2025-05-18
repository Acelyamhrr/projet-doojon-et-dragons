package affichable.equipements;

public class Armure extends Equipement {
    private final int m_classeArmure;
    private final boolean m_estLourde;

    public Armure(String nom) {
        super(nom);

        switch (nom.toLowerCase()) {
            case "armure d'écailles", "armure d'ecailles" -> {
                this.m_classeArmure = 9;
                this.m_estLourde = false;
            }
            case "demi-plate" -> {
                this.m_classeArmure = 10;
                this.m_estLourde = false;
            }
            case "cotte de mailles" -> {
                this.m_classeArmure = 11;
                this.m_estLourde = true;
            }
            case "harnois" -> {
                this.m_classeArmure = 12;
                this.m_estLourde = true;
            }
            default -> throw new IllegalArgumentException("Armure inconnue : " + nom);
        }
    }

    public int getClasseArmure() {
        return m_classeArmure;
    }

    public boolean estLourde() {
        return m_estLourde;
    }

    @Override
    public int getModificateurVitesse() {
        return m_estLourde ? 4 : 0;
    }

    @Override
    public String getTypeEquipement() {
        return "Armure";
    }

    @Override
    public String toString() {
        return super.toString() + " (Classe armure : " + m_classeArmure + ", " + (m_estLourde ? "lourde" : "légère") + ")";
    }

    @Override
    public String getAffichage() {
        return " @ ";
    }
}

