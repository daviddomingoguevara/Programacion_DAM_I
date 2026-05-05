import java.util.Scanner;
import java.util.Arrays;

public class Ej15ok {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar el número de elementos
        System.out.print("Ingrese el número de elementos (n): ");
        int n = scanner.nextInt();

        // Crear un array para almacenar los números
        int[] numeros = new int[n];

        // Solicitar los números
        System.out.println("Ingrese " + n + " números:");
        for (int i = 0; i < n; i++) {
            numeros[i] = scanner.nextInt();
        }

        // Arrays para almacenar los pares e impares
        int[] pares = new int[n];
        int[] impares = new int[n];
        int countPares = 0, countImpares = 0;

        // Separar los números en pares e impares
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) {
                pares[countPares++] = numeros[i];
            } else {
                impares[countImpares++] = numeros[i];
            }
        }

        // Crear arrays de tamaño adecuado
        pares = Arrays.copyOf(pares, countPares);
        impares = Arrays.copyOf(impares, countImpares);

        // Ordenar los arrays
        Arrays.sort(pares);
        Arrays.sort(impares);

        // Mostrar los resultados
        System.out.println("Números pares ordenados: " + Arrays.toString(pares));
        System.out.println("Números impares ordenados: " + Arrays.toString(impares));

        scanner.close();
    }
}
