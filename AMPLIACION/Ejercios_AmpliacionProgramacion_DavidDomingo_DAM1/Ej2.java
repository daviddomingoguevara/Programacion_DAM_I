import java.util.Scanner;// Importamos la clase Scanner para poder introducir datos por la terminal

public class Ej2 {//Vamos a crear un ejercicio en el que a partir de un numero debemos calcular cuantos numeros más hay que añadir para que sea múltiplo de 7
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        /*En este ejercicio la cantidad máxima que deberemos sumar será 7 como máximo */
        int num,resto; // Declaramos una variable para almacenar el número introducido por el usuario
        String resultado;
        System.out.print("Introduce un número entero: "); // Pedimos al usuario que introduzca un número entero 
        num = scanner.nextInt(); // Leemos el número introducido por el usuario
                                 //Al utilizar "Int" estamos indicando que el valor que podemos utilizar es un número entero

        
         resto = num%7; // Calculamos el resto de la división del número entre 7
         System.out.println("El resto de dividir "+num+" entre 7 es: "+resto); // Mostramos el resto del nuemro introducido

         resultado = resto==0?"El resto es 0 y por tanto ya es múltiplo":"El numero no es múltiplo de 7, Para que "+num+" sea múltiplo de 7 hay que añadirle: "+(7-resto)+" unidades"; // Calculamos cuantos números hay que añadir para que sea múltiplo de 7
         System.out.println(resultado);

         scanner.close(); // Cerramos el objeto Scanner
    }
}
