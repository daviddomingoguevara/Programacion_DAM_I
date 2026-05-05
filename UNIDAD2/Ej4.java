import java.util.Scanner;

public class Ej4{
    public static void main(String[]args){
        Scanner miEscaner = new Scanner(System.in);
        int a;
        int b;

        System.out.println("Introduce un numero entero: ");
        a = miEscaner.nextInt();

        b= a+2;
        System.out.println("El numero introducido, "+a+" + 2 es: "+b);

        miEscaner.close();



       
    }   
}