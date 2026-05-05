import java.util.Scanner;// Invocamos la clase Scanner

public class Ej3 {//Vamos a crear un ejercicio 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce un numero entero: ");
        int num = scanner.nextInt();
        int factorial = 1;
        if (num < 0) {//Para comprobar que es positivo
            System.out.println("El factorial puede calcularse para números negativos.");
        } else {
            // Calcular el factorial
            for (int i = 1; i <= num; i++) {
                factorial *= i;
            }
            
            // Mostrar el resultado
            System.out.println("El factorial de " + num + " es: " + factorial);




         scanner.close(); // Cerramos el objeto Scanner
    }
}
}