package equipements;

public abstract class Equipement {
    private final String m_nom;

    public Equipement(String nom) {
        this.m_nom = nom;
    }

    public String getNom() {
        return m_nom;
    }


}
