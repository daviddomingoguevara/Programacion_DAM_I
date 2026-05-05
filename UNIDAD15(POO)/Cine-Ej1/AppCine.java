public class AppCine {
    public static void main(String[] args) {
        //referencia
        Cine cine1;

        //Crear el objeto constructor
        cine1 = new Cine("Yelmo Cines", "Madrid", 25);


        System.out.println("El cine1 se llama "+cine1.nombreCine);
        System.out.println("El cine1 está ubicado en: "+cine1.ciudadCine);
        System.out.println("El cine1 tiene "+cine1.anyosAntiguedad+" años de antigüedad");
    }
    
}
