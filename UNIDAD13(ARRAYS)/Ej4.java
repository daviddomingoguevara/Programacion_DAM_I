
import java.util.Scanner;

public class Ej4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] decimales = new double[5];
        System.out.println("Introduce un numero decimal para almacenar en el array: ");
        for (int i = 0; i < decimales.length; i++) {
            decimales[i] = sc.nextDouble();

        }

        System.out.println("Los numeros introducidos son: ");

        for (double n : decimales) {
            System.out.println(n);
        }
        sc.close();
    }

}
