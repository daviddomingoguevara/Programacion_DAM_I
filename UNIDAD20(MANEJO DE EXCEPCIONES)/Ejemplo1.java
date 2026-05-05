
public class Ejemplo1 {

    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            //cuando b vale 0 , salta la exvepcion en esta línea
            //todo lo que viene a ccontinuación no se ejecuta
            int resultado = a / b;
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre 0");
        }

        System.out.println("El programa continua");

    }
}
