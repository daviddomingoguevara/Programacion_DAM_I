import java.util.Scanner;// Invocamos la clase Scanner

public class Ej6 {//Vamos a crear un ejercicio 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce un numero entero: ");
        int num = scanner.nextInt();
        for (int i = 0; i < num; i++) {
            if (i % 2 == 0) { // Si i es par
                continue;     // Salta esta iteración
        }
         System.out.println(i); // Imprime el número si es impar
}

         scanner.close(); // Cerramos el objeto Scanner
    }
}