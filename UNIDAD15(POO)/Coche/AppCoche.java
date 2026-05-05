
public class AppCoche {

    public static void main(String[] args) {
        //crear la referencia que se utilizará para el objeto coche
        Coche coche1;

        //Crear el objeto con NEW + CONSTRUCTOR y asignarlo a la referencia anterior
        coche1 = new Coche("SEAT", "IBIZA", 2005, 5);
        Coche coche2 = new Coche("SEAT", "LEON ", 2021, 5);
        Coche coche3 = new Coche("AUDI", "A6");


        coche1.arrancar();
        //System.out.println("El coche1 es un un "+coche1.marca.toLowerCase());
        coche2.arrancar(); 
        coche1.acelerar();
        coche2.frenar();
    }

}
