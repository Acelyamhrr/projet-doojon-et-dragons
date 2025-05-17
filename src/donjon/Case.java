package donjon;

/**
 * une case du donjon : peut contenir un obstacle ou un élément affichable
 */
public class Case {
    private boolean obstacle = false;
    private Affichable contenu;     // qu'est ce qui est sur la case ? (perso, objet ...)
    private Affichable nonVisible;
    
    public Case() {
    }

    /**
     * vérifie si la case est libre (pas d'obstacle / contenu)
     */
    public boolean estLibre() {
        return !obstacle && contenu == null;
    }

    public void placerObstacle()  {
        obstacle = true;
    }

    public void placerContenu(Affichable a) {
        contenu = a;
    }

    public void placerNonVisible(Affichable a) {
        this.nonVisible = a;
    }

    public void vider() {
        contenu = null;
    }

    /**
     * ce qui sera affiché à l'écran :
     * - [ ] : obstacle
     * - nom/initiale : contenu
     * - . : vide
     */
    public String getAffichage() {
        if (obstacle) return "[ ]";

        if (contenu != null) {
            // Si c’est un personnage ou monstre, on affiche ça en priorité
            String type = contenu.getType();
            if (type.equals("p") || type.equals("m")) {
                return contenu.getAffichage();
            }
            return contenu.getAffichage();
        }
        return " . ";
    }

    public Affichable getContenu() {
        return contenu;
    }
    public Affichable getNonVisible() {return nonVisible;}

    public boolean estObstacle() {
        return obstacle;
    }

    public void retirerCombattant() {
        this.vider();
    }




}
