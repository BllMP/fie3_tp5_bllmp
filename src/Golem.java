public class Golem extends Creature {


    public Golem(){
        super("Golem",5,5,10);
    }
    

    @Override
    public void subirDegats(int n) throws Exception {
        // TODO Auto-generated method stub
        super.subirDegats(Math.max(0, n - 2));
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
