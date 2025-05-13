package donjon;


public class Case {
    private boolean obstacle = false;
    private Affichable contenu;

    public boolean estObstacle() {
        return obstacle;
    }

    public void placerObstacle() {
        this.obstacle = true;
    }

    public void placerPersonnage() {

    }

    public void retirerObstacle() {
        this.obstacle = false;
    }

    public Affichable getContenu() {
        return contenu;
    }

    public void setContenu(Affichable contenu) {
        this.contenu = contenu;
    }

    public void vider() {
        this.contenu = null;
    }

    public String getAffichage() {
        if (obstacle) return "[ ]";
        if (contenu != null) return contenu.getAffichage();
        return " . ";
    }

}
