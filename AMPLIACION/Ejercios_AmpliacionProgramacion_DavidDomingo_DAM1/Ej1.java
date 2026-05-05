import java.util.Scanner;// Importamos la clase Scanner para leer la entrada del usuario

public class Ej1 {//Vamos a crear un ejercicio en el que debemos calcular el precio del IVA añadido de un producto
/*Sabemos que el IVA es un 21% */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        double precioIVA; // Declaramos una variable para almacenar el precio con IVA
        final double IVA = 0.21; // Declaramos una variable para almacenar el porcentaje del IVA
                                 //utilizamos "final" para indicar que esta variable no va a cambiar su valor
        double precioFinal; // Declaramos una variable para almacenar el precio final con IVA
        

        System.out.print("Introduce el precio del producto al que posteriormente aplicar el IVA: "); // Pedimos al usuario que introduzca el precio del producto
        double precioInicial = scanner.nextDouble(); // Leemos el precio del producto sin IVA
                                                    //Al utilizar "Double" estamos indicando que el valor que podemos utilixar un número decimal

        precioIVA = (precioInicial *IVA); // Calculamos el precio del IVA
        precioFinal = precioInicial + precioIVA; // Calculamos el precio final con IVA
        
        System.out.println("El impuesto añadido tiene un valor de : " + precioIVA+" euros"); // Mostramos el precio del IVA al usuario
        System.out.println("El precio del producto CON IVA son : " + precioFinal+" euros"); // Mostramos el precio con IVA al usuario

        scanner.close(); // Cerramos el objeto Scanner                                        
    }
}