package affichage;

public class AffichageDée {

    public AffichageDée(){}
    public int lancerDe() {
        return (int) (Math.random() * 6) + 1;
    }

    public String afficherDe() {
        return "Vous avez optenu un : " +Integer.toString(lancerDe());
    }
}
