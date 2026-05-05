import java.util.Scanner;// Importa la clase Scanner para leer la entrada del usuario

public class Ej3 {//Escribe un programa java que determine si un año, introducido por el usuario, es bisiesto o no
    public static void main(String[] args) {
    Scanner escaner = new Scanner(System.in);// Crea un objeto Scanner para leer la entrada del usuario
    int anyo;// Declara una variable para almacenar el año
    boolean resultado;
    System.out.println("Ingrese un año: ");// Solicita al usuario que ingrese un año
    anyo =escaner.nextInt();// Lee el año ingresado por el usuario
    if(anyo%4==0&&anyo%100!=0){//Si el año es divisible entre cuatro pero NO divisible entre 100 entonces si es bisiesto
        resultado=true;

    }else if (anyo%400==0){//Si el año es múltiplo de 400 es bisiesto
        resultado=true;
    }   else{//Si el año no cumple ninguna de las condiciones anteriores, no es bisiesto
        resultado=false;
    }
    System.out.println("¿El año " + anyo + " es bisiesto? " + resultado);
    escaner.close();// Cierra el objeto Scanner para liberar recursos


    }
}