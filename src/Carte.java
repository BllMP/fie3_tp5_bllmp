public abstract class Carte {

    private String identifiant;
    private String nom;
    private int coutEnergie;

    @Override 
    public String toString() {
        return "Identifiant : " + identifiant
        + " / " + "nom : " + nom + " / " + "Cout Energie : "
        + coutEnergie;
    }

}
