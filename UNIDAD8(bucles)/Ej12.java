import java.util.Scanner;

public class Ej12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int suma = 0;
        int numeroAnterior = -1; // Usamos -1, ya que no esperamos que el usuario introduzca ese valor

        while (true) {
            System.out.println("Introduce un número entero: ");
            int numero = scanner.nextInt();

            // Comprobamos si el número es el mismo que el anterior
            if (numero == numeroAnterior) {
                System.out.println("Valor repetido. El total de la suma es: " + suma);
                break; // Termina el programa si el valor se repite
            }

            suma += numero; // Acumula la suma
            numeroAnterior = numero; // Guarda el número para la próxima comparación
        }

        scanner.close(); // Cerramos el scanner
    }
}
