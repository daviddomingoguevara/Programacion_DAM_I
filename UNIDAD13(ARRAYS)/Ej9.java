import java.util.Arrays;
import java.util.Scanner;

public class Ej9 {

    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar al usuario el tamaño del array
        System.out.print("Ingrese el tamaño del array: ");
        int n = scanner.nextInt();

        // Crear el array con el tamaño solicitado
        int[] t = new int[n];

        // Solicitar al usuario los valores para el array
        System.out.println("Ingrese " + n + " números para el array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            t[i] = scanner.nextInt();
        }

        // Solicitar al usuario el valor clave que desea buscar
        System.out.print("Ingrese el valor clave que desea buscar: ");
        int clave = scanner.nextInt();

        // Llamamos a la función buscar
        int posicion = buscar(t, clave);

        // Mostrar el resultado
        if (posicion != -1) {
            System.out.println("La clave " + clave + " se encuentra en la posición: " + posicion);
        } else {
            System.out.println("La clave " + clave + " no se encuentra en el array.");
        }

        scanner.close(); // Cerrar el scanner para evitar fugas de recursos
    }

    // Función que busca de forma secuencial en el array 't' el valor 'clave'
    public static int buscar(int[] t, int clave) {
        // Copiamos el array 't' en un nuevo array utilizando Arrays.copyOf()
        int[] copia = Arrays.copyOf(t, t.length);  // Hace una copia del array t
        
        // Recorremos el array 'copia' de forma secuencial
        for (int i = 0; i < copia.length; i++) {
            if (copia[i] == clave) {
                return i;  // Si encontramos la clave, devolvemos su posición
            }
        }
        return -1;  // Si no encontramos la clave, devolvemos -1
    }
}
