public abstract class  Creature extends Carte implements Combattant{
    protected int attaque;
    protected int pointsVie;
    protected int pointsVieMax;

    public Creature(String id, String nom , int energie, int att, int pointsVie, int pointsVieMax){
        super(id, nom, energie);
        this.attaque = att;
        this.pointsVie = pointsVie;
        this.pointsVieMax = pointsVieMax;
    }

    public int getAttaque(){
        return  attaque;
    }

    public int getPointsVie(){
        return pointsVie;
    }


    public int getPointsVieMax(){
        return pointsVieMax;
    }

    public void subirDegats(int n) throws Exception{
        if(n < 0){
            throw new Exception("L'input doit etre strictement positif!");
        }else{
             pointsVie -= n;
        }
       
        if(pointsVie == 0){
            pointsVie = 0;
        }
    }

    public boolean estDetruit(){
        if(pointsVieMax == 0){
            return true;
        }

        return false;
    }

}
