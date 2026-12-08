public abstract class  Creature extends Carte implements Combattant{
    protected int attaque;
    protected int pointsVie;
    protected int pointsVieMax;

    public Creature(String id, String nom , int energie, int att, int pointsVieMax){
        super(id, nom, energie);
        this.attaque = att;
        this.pointsVie = pointsVieMax;
        this.pointsVieMax = pointsVieMax;
    }

    public Creature(String nom,int energie, int att, int pvMax){
        super(nom, energie);
        this.attaque = att;
        this.pointsVie = pvMax;
        this.pointsVieMax = pvMax;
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

    @Override 
    public void subirDegats(int n) throws Exception{
        if(n < 0){
            throw new Exception("L'input doit etre strictement positif!");
        }else{
             pointsVie -= n;
        }

        if(pointsVie < 0){
            pointsVie = 0;
        }
    }

    @Override 
    public boolean estDetruit(){

        return pointsVie == 0;
    }

    @Override 
    public void attaquer(Attaquable cible) throws Exception{
        cible.subirDegats(this.getAttaque());
    }

}
