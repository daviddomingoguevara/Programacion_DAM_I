public class AppFacturas {
     public static void main(String[] args) {

        Presupuesto p1 = new Presupuesto("P001",1000);
        Presupuesto p2 = new Presupuesto("P002",500);

        System.out.println("---- PRESUPUESTO 1 ----");
        System.out.println(p1);

        p1.confirmarPresupuesto();
        System.out.println(p1.getFactura());

        System.out.println("\n---- PRESUPUESTO 2 ----");
        System.out.println(p2);

        p2.cancelarPresupuesto();
        p2.confirmarPresupuesto(); // no debe permitirlo

        System.out.println("\nFactura de p2: " + p2.getFactura());
    }
    
}
