package affichable.equipements;

import java.util.Random;

public class Arme extends Equipement {
    private final String m_degats;
    private final int m_portee;
    private final boolean m_estArmeDeGuerrem_;
    private final boolean m_estDistance;
        private int m_bonusSort = 0;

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
            case "épée à deux mains" -> {
                this.m_degats = "2d6";
                this.m_portee = 1;
                this.m_estArmeDeGuerrem_ = true;
                this.m_estDistance = false;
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
    
    @Override
    public int getModificateurVitesse() {
        return m_estArmeDeGuerrem_ ? 2 : 0;
    }

    public int calculerDegats() {
        Random rnd = new Random();
        int base = switch (m_degats) {
            case "1d4" -> rnd.nextInt(4) + 1;
            case "1d6" -> rnd.nextInt(6) + 1;
            case "1d8" -> rnd.nextInt(8) + 1;
            default -> 0;
        };
        return base + m_bonusSort;
    }

    @Override
    public String getTypeEquipement() {
        return "Arme";
    }

    @Override
    public String toString() {
        return super.toString() + " (dégâts: " + m_degats + ", portée: " + m_portee + (m_estDistance ? ", distance" : ", CàC") + ")";
    }

    public void ajouterBonus(int bonus) {
        m_bonusSort += bonus;
    }



}
