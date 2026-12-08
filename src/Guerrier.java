public class Guerrier extends Creature {
    
    public Guerrier(){
        super("Guerrier",3,4,6);

    }

    protected Guerrier(String particulier){
        super("Guerrier",3,4,6);
        
    }

     @Override
    public void subirDegats(int n) throws Exception {
        // TODO Auto-generated method stub
        super.subirDegats(getPointsVieMax() - n);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "Nom : " + super.getNom()
        + " / " + " Energie : " + super.getCoutEnergie() 
        +  " / " + " Attaque : " + super.getAttaque()
        + " / " + " PV Max : " + super.getPointsVieMax();
    }
}
