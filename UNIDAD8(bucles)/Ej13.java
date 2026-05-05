import java.util.Scanner;

public class Ej13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String color;
        int totalColores = 0;
        int contadorAzul = 0;

        System.out.println("Introduce un color: ");
        color = scanner.nextLine(); // Lee el color introducido

        while (!color.equalsIgnoreCase("negro")) {            // Si el color es "negro" (sin importar mayúsculas/minúsculas), se detiene

            System.out.println("Introduce un color: ");
            color = scanner.nextLine(); // Lee el color introducido

            

            // Aumenta el contador total
            totalColores++;

            // Si el color es exactamente "azul" (sensible a mayúsculas)
            if (color.equals("azul")) {
                contadorAzul++;
            }
        }

        // Muestra los resultados
        System.out.println("Número total de colores introducidos (sin contar 'negro'): " + totalColores);
        System.out.println("Número de veces que se introdujo 'azul': " + contadorAzul);

        scanner.close();
    }
}
