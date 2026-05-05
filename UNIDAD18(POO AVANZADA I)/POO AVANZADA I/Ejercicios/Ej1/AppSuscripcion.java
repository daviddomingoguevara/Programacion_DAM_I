public class AppSuscripcion {
    public static void main(String[] args) {
        Plataforma p1 = new Plataforma("Netflix", 3);

        Suscripcion s1 = new SuscripcionBasica("SB001", "pepe", 10);
        Suscripcion s2 = new SuscripcionPremium( "SP002", "Juan", 2);
        Suscripcion s3 = new SuscripcionEstudiante("SE001", "Alba", 7);

        p1.addSuscripcion(s1);
        p1.addSuscripcion(s2);
        p1.addSuscripcion(s3);
        

        System.out.println(p1);
        System.out.println("----------------------");
        p1.mostrarSuscripciones();
        System.out.println("----------------------");
        System.out.println("El total de ingresos mensuales es: "+p1.calcularIngresosMensuales());
        

        


    }
    
}
