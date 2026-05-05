import java.util.Scanner;

public class Ej1While {//Vamos a crear un ejercicio que Implementa la aplicación Eco, que pide al usuario un número y muestra enpantalla la salida:

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner 
        System.out.println("Introduce el nuemro de veces que desea que aparezca eco");
        int i = 0;
        int num = scanner.nextInt();
        while (i<num){
            System.out.println("Eco");
            i ++;
        }    
         scanner.close(); // Cerramos el objeto Scanner

    }
}

