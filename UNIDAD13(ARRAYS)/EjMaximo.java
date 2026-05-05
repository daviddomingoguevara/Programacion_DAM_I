import java.util.Scanner;

public class EjMaximo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[4];

        System.out.println("Introduce 4 números enteros:");

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextInt();
        }

        int maximo = obtenerMaximo(numeros);

        System.out.println("El número máximo es: " + maximo);
    }

    // Función que devuelve el máximo de un array de enteros
    public static int obtenerMaximo(int[] array) {
        int max = array[0];  // Suponemos que el primero es el máximo

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        return max;
    }
}