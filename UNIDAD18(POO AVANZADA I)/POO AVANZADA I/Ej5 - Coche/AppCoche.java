public class AppCoche {
    public static void main(String[] args) {
        Coche coche = new Coche(4);

        coche.addRueda("Michelin",16 );
        coche.addRueda("Pirelli",16 );
        coche.addRueda("Michelin",16 );
        coche.addRueda("Pirelli",16 );

        System.out.println(coche);
    }
    
}
