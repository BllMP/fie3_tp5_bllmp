public abstract class Carte {

    private String identifiant;
    private String nom;
    private int coutEnergie;

    public Carte(String id, String nom , int energie){
        this.identifiant = id;
        this.nom = nom;
        this.coutEnergie = energie;
    }

    public Carte(String nom, int energie){
        this.nom = nom;
        this.coutEnergie = energie;
    }

    public String getId(){
        return identifiant;
    }

    public String getNom(){
        return nom;
    }

    public int getCoutEnergie(){
        return  coutEnergie;
    }


    @Override 
    public String toString() {
        return "Identifiant : " + identifiant
        + " / " + "nom : " + nom + " / " + "Cout Energie : "
        + coutEnergie;
    }

}
