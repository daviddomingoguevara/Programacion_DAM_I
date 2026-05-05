import java.util.Scanner;

public class Ej5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir datos al usuario
        System.out.print("Introduce la base: ");
        int base = sc.nextInt();

        System.out.print("Introduce el exponente: ");
        int exponente = sc.nextInt();

        // Llamar a la función recursiva
        int resultado = potencia(base, exponente);

        // Mostrar el resultado
        System.out.println(base + " elevado a " + exponente + " es: " + resultado);

        sc.close();
    }

    // Función recursiva para calcular la potencia
    public static int potencia(int base, int exponente) {
        if (exponente == 0) {
            return 1; // Caso base
        } else if (exponente > 0) {
            return base * potencia(base, exponente - 1); // Caso recursivo
        } else {
            // Si el exponente es negativo, devolvemos 0 (ya que trabajamos con enteros)
            System.out.println("El exponente debe ser un número entero positivo.");
            return 0;
        }
    }
}