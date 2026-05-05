import java.util.Scanner;// Importa la clase Scanner para leer la entrada del usuario

public class Ej2 {//Escribe un programa java que determine si los asistentes a un evento musical tienen acceso preferente
    public static void main(String[] args) {
    Scanner escaner = new Scanner(System.in);// Crea un objeto Scanner para leer la entrada del usuario
    int edad;// Declara una variable para almacenar la edad del asistente
    System.out.println("Ingrese su edad: ");// Solicita al usuario que ingrese su edad
    edad =escaner.nextInt();// Lee la edad ingresada por el usuario
    if (edad<16||edad>65) {// Si el cliente es socio
        
        System.out.println("El sujeto tiene acceso preferente");// Muestra el total a pagar con descuento
    } else {// Si el cliente no es socio
        System.out.println("El sujeto no tiene acceso preferente");// Muestra el total a pagar sin descuento
        //A continuación, preguntamos si el acompañante cumple los requisisitos de edad anteriores
        //En caso afirmativo, el asistente tendrá acceso preferente
        System.out.println("Introduce la edad de su acompañante: ");// Solicita al usuario que ingrese su edad
        int edadAcompanante = escaner.nextInt();// Lee la edad ingresada por el usuario
        if (edadAcompanante<16||edadAcompanante>65) {
            System.out.println("El sujeto tiene acceso preferente dado que va con un acompañante con acceso preferente  ");
        } else {
            System.out.println("El sujeto no tiene acceso preferente");
        }
    }
    escaner.close();// Cierra el objeto Scanner para liberar recursos
}
}