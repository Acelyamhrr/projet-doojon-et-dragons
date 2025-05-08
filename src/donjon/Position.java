package donjon;

public class Position {
    private int ligne;
    private int colonne;

    public Position(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Position pos) {
            return this.ligne == pos.ligne && this.colonne == pos.colonne;
        }
        return false;
    }
}


