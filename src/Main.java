public class Main {
    public static void main(String[] args) throws Exception {

        Guerrier g = new Guerrier();
        Golem go = new Golem();

        System.out.println(g.toString());

        System.out.println(go.toString());


        System.out.println(go.getPointsVie());


        g.attaquer(go);

        System.out.println(go.getPointsVie());
    }
}
