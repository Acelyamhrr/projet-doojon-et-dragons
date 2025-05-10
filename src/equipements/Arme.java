package equipements;

public class Arme extends Equipement {
    private final String m_degats;
    private final int m_portee;
    private final Boolean m_estArmeDeGuerrem_;
    private final Boolean m_estDistance;

    public Arme(String nom) {
        super(nom);

        switch (nom.toLowerCase()) {
            case "bâton", "masse d'armes" -> {
                this.m_degats = "1d6";
                this.m_portee = 1;
                this.m_estArmeDeGuerrem_ = false;
                this.m_estDistance = false;
            }

            case "épée longue", "rapière" -> {
                this.m_degats = "1d8";
                this.m_portee = 1;
                this.m_estArmeDeGuerrem_ = true;
                this.m_estDistance = false;
            }
            case "arbalète légère" -> {
                this.m_degats = "1d8";
                this.m_portee = 16;
                this.m_estArmeDeGuerrem_ = false;
                this.m_estDistance = true;
            }
            case "fronde" -> {
                this.m_degats = "1d4";
                this.m_portee = 6;
                this.m_estArmeDeGuerrem_ = false;
                this.m_estDistance = true;
            }
            case "arc court" -> {
                this.m_degats = "1d6";
                this.m_portee = 16;
                this.m_estArmeDeGuerrem_ = false;
                this.m_estDistance = true;
            }
            default -> throw new IllegalArgumentException("Arme inconnue : " + nom);
        }
    }

    public String getDegats() {
        return m_degats;
    }

    public int getPortee() {
        return m_portee;
    }

    public boolean estArmeDeGuerre() {
        return m_estArmeDeGuerrem_;
    }

    public boolean estDistance() {
        return m_estDistance;
    }

    public int getBonusForce() {
        return m_estArmeDeGuerrem_ ? 4 : 0;
    }

    public int getMalusVitesse() {
        return m_estArmeDeGuerrem_ ? 2 : 0;
    }

    @Override
    public String toString() {
        return super.getNom() + " (dégâts: " + m_degats + ", portée: " + m_portee + (m_estDistance ? ", distance" : ", CàC") + ")";
    }
}
