import java.util.Scanner;

public class Ej3{
    public static void main(String[]args){
        int a;
        int b;

        Scanner miEscaner = new Scanner(System.in);

         System.out.println("Introduce el primer numero entero: ");

         a  = miEscaner.nextInt();

         System.out.println("Introduce el segundo numero entero: ");

        b  = miEscaner.nextInt();

        int resultado = a + b;

        System.out.println("El resultado de la suma de: "+a+" y "+b+" es: "+resultado);

        miEscaner.close();


    }
}