package unit03.PracticingForPracticum;

public class Cars {
    private String name;
    private int HP;
    private int torque;
    private int weight;
    private int race_points;

    public Cars(String name, int HP, int torque, int weight) {
        this.name = name;
        this.HP = HP;
        this.torque = torque;
        this.weight = weight;
        this.race_points = race_points();
    }

    @Override
    public String toString() {
        return(name + " | " + race_points());
    }

    public int race_points() {
        int powerpoints = HP*torque;
        int points = powerpoints/weight;
        return points;
    }

    public void bonus() {

    }

    public static void main(String[] args) {
        Cars R8audi = new Cars("Audi R8", 602,413, 3800);
        Cars HellcatChar = new Cars("Dodge Charger SRT Hellcat", 717, 650, 4500);
        Cars Miat = new Cars("Mazda Miata", 181, 151, 2350);
        Cars irocZ = new Cars("Camaro IROC-Z", 240, 345, 3400);
        Cars chiron = new Cars("Bugatti Chiron", 1500, 1200, 4400);
        Cars revuelto = new Cars("Lamborghini Revuelto" , 1001, 793, 3910);
        Cars zl11le = new Cars("Camaro ZL1 1le", 650, 650, 3900);
        Cars camSS = new Cars("Camaro SS", 455, 455, 3746);
        Cars n350z = new Cars("Nissan 350z", 300, 260,3320);
        Cars bimmerM2 = new Cars("BMW M2", 453, 406, 3800);
        Cars typeR = new Cars("Civic TypeR", 315, 310, 3200);
        Cars newEdge = new Cars("Ford Mustang GT NewEdge", 260, 302, 3300);

        System.out.println("\t\tCars \n=====================================");
        System.out.println(R8audi);
        System.out.println(HellcatChar);
        System.out.println(Miat);
        System.out.println(irocZ);
        System.out.println(chiron);
        System.out.println(revuelto);
        System.out.println(zl11le);
        System.out.println(camSS);
        System.out.println(n350z);
        System.out.println(bimmerM2);
        System.out.println(typeR);
        System.out.print(newEdge);

    }

}
