import java.util.Scanner;// Invocamos la clase Scanner

public class Ej10 {//Vamos a crear un ejercicio Diseña un programa que solicite un número entero ‘N’. A continuación,solicitará al usuario N números y finalizará imprimiendo la media de todos los valores.

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("introduce un numero entero 'n' ");
        double n = scanner.nextDouble();

        System.out.println("introduce una cantidad de numeros: ");
        double m = scanner.nextDouble();

        double resultado=0;

        for(int i =1; i<m; i++){
           System.out.println("introduce el numero entero 'n' numero "+(i+1));
            double N = scanner.nextInt(); 
            resultado = resultado+N;

        }
        System.out.println("La suma de todos los nuemros es: "+(resultado+n));
        double media = resultado/(m-1);
        System.out.println("La media es: "+media);

        scanner.close(); // Cerramos el objeto Scanner
    }
}