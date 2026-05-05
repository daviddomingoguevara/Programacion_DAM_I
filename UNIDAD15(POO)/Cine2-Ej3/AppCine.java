public class AppCine {
    public static void main(String[] args) {
        //referencia
        Cine cine1;

        //Crear el objeto constructor
        cine1 = new Cine("Yelmo Cines", "Madrid");
        Cine cine2 = new Cine("CinesAzul", "Valencia");
        Cine cine3 = new Cine("IMAX VALLADOLID", "Valladollid");


        System.out.println("El cine1 se llama "+cine1.nombreCine);
        System.out.println("El cine1 está ubicado en: "+cine1.ciudadCine);

        System.out.println("El cine2 se llama "+cine2.nombreCine);
        System.out.println("El cine2 está ubicado en: "+cine2.ciudadCine);

        System.out.println("El cine3 se llama "+cine3.nombreCine);
        System.out.println("El cine3 está ubicado en: "+cine3.ciudadCine);
    }
    
}
