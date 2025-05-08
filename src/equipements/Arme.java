package equipements;

public class Arme extends Equipement {
    private final String degats;
    private final int portee;
    private final boolean estArmeDeGuerre;
    private final boolean estDistance;

    public Arme(String nom) {
        super(nom);

        switch (nom.toLowerCase()) {
            case "bâton", "masse d'armes" -> {
                this.degats = "1d6";
                this.portee = 1;
                this.estArmeDeGuerre = false;
                this.estDistance = false;
            }

            case "épée longue", "rapière" -> {
                this.degats = "1d8";
                this.portee = 1;
                this.estArmeDeGuerre = true;
                this.estDistance = false;
            }
            case "arbalète légère" -> {
                this.degats = "1d8";
                this.portee = 16;
                this.estArmeDeGuerre = false;
                this.estDistance = true;
            }
            case "fronde" -> {
                this.degats = "1d4";
                this.portee = 6;
                this.estArmeDeGuerre = false;
                this.estDistance = true;
            }
            case "arc court" -> {
                this.degats = "1d6";
                this.portee = 16;
                this.estArmeDeGuerre = false;
                this.estDistance = true;
            }
            default -> throw new IllegalArgumentException("Arme inconnue : " + nom);
        }
    }

    public String getDegats() {
        return degats;
    }

    public int getPortee() {
        return portee;
    }

    public boolean estArmeDeGuerre() {
        return estArmeDeGuerre;
    }

    public boolean estDistance() {
        return estDistance;
    }

    public int getBonusForce() {
        return estArmeDeGuerre ? 4 : 0;
    }

    public int getMalusVitesse() {
        return estArmeDeGuerre ? 2 : 0;
    }

    @Override
    public String toString() {
        return super.getNom() + " (dégâts: " + degats + ", portée: " + portee + (estDistance ? ", distance" : ", CàC") + ")";
    }
}
