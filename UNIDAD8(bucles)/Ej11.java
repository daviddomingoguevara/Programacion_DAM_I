import java.util.Scanner;

public class Ej11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String palabra;
        System.out.println("Introduce una palabra en minúsculas: ");
        palabra = scanner.nextLine();

        while (!palabra.equals("fin")) {            // Si el usuario escribe "fin", se detiene el programa

            System.out.println("Introduce una palabra en minúsculas: ");
            palabra = scanner.nextLine();

           

            // Convierte la palabra a mayúsculas y la muestra
            System.out.println("En mayúsculas: " + palabra.toUpperCase());
        }
        System.out.println("Programa finalizado.");

        scanner.close();
    }
}
