import java.util.Scanner;// Invocamos la clase Scanner

public class Ej8 {//Vamos a crear un ejercicio en el que a partir de 10 numeros introducidos, obtengas el resultado de multiplicar todos ellos.
    public static void main(String[] args) {
        int i =0;
        int resultado= 1;
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        
        for (i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numero = scanner.nextInt();
            resultado = resultado*numero; // Multiplica el producto actual por el nuevo número
        }

        System.out.println("El resultado de la multiplicación es: " + resultado);
        scanner.close(); // Cerramos el objeto Scanner
    }
}