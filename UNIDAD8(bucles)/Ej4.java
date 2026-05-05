import java.util.Scanner;// Invocamos la clase Scanner

public class Ej4{//Vamos a crear un ejercicio 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce el primer numero");
        int num1 = scanner.nextInt();

        System.out.println("Introduce el segundo numero");
        int num2 = scanner.nextInt();
        int i = 0;
        int suma = 0;

        while (i<(num1-num2)){
            suma += suma  ;
            i ++;
            
            
            
        }  
        System.out.println(suma);  
         scanner.close(); // Cerramos el objeto Scanner
    }
}