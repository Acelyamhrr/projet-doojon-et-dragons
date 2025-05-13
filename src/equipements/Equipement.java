package equipements;

public abstract class Equipement {
    private final String m_nom;

    public Equipement(String nom) {
        this.m_nom = nom;
    }

    public String getNom() {
        return m_nom;
    }

    public abstract String getTypeEquipement();

    @Override
    public String toString() {
        return m_nom;
    }


}
