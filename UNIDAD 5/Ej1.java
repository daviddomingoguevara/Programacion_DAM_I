import java.util.Scanner;// Importa la clase Scanner para leer la entrada del usuario

public class Ej1 {//Desarrolla un programa para uso en la caja de una pizzería, para calcular el total de los pedidos
    public static void main(String[] args) {
    Scanner escaner = new Scanner(System.in);// Crea un objeto Scanner para leer la entrada del usuario
    int numPizzas;// Declara una variable para almacenar el número de pizzas
    boolean socio;// Declara una variable para almacenar si el cliente es socio o no
    System.out.println("Ingrese el número de pizzas que desea: ");// Solicita al usuario que ingrese el número de pizzas
    numPizzas =escaner.nextInt();// Lee el número de pizzas ingresado por el usuario
    System.out.println("¿Es usted socio? (true/false): ");// Solicita al usuario que indique si es socio o no
    socio = escaner.nextBoolean();// Lee la respuesta del usuario sobre si es socio o no

    if (socio) {// Si el cliente es socio
        double total = (numPizzas*9)-(numPizzas*3);//
        System.out.println("El total a pagar con descuento en euros es de " + total);// Muestra el total a pagar con descuento
    } else {// Si el cliente no es socio
        double total = numPizzas * 9;// Calcula el total sin descuento
        System.out.println("El total a pagar en euros es: " + total);// Muestra el total a pagar sin descuento
    }
    escaner.close();// Cierra el objeto Scanner para liberar recursos
}


    
}
