public class AppPerro {
    public static void main(String[] args) {
        Animal a1 = new Animal("Pastor Aleman", 24.3);
        System.out.println(a1);
        a1.emitirSonido();
        
        Perro p1 = new Perro(14, "Bulldog", 12.8);
        p1.emitirSonido();
        System.out.println(p1);

    }

   
    
}
