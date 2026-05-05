
import java.util.Scanner;

public class PruebaEscaner {
    public static void main(String[] args) {

        int numero;
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce un número entero: ");
        /*
         * if(teclado.hasNextInt()){
         * numero = teclado.nextInt();
         * System.out.println("Número introducido: "+numero);
         * }else{
         * System.out.println("El número introducido no es un entero.");
         * }
         */

        while (!teclado.hasNextInt()) {
            System.out.println("El número introducido no es válido");
            teclado.next();
        }

        numero = teclado.nextInt();
        System.out.println("Número introducido: " + numero);

    }

}
