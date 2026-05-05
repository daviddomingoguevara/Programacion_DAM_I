import java.util.Scanner;

public class Ej14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        // Pedir un número positivo
        do {
            System.out.print("Introduce un número positivo: ");
            numero = scanner.nextInt();
        } while (numero <= 0);

        System.out.println("Los dígitos en orden inverso son:");

        // Mostrar los dígitos de derecha a izquierda
        while (numero > 0) {
            int digito = numero % 10; // Obtiene el último dígito
            System.out.println(digito);
            numero = numero / 10; // Elimina el último dígito
        }

        scanner.close();
    }
}
