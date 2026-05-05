import java.util.Scanner;

public class Ej2{
    

    public static void main(String[]args){
        int a;
        int b;

        Scanner miEscaner = new Scanner(System.in);

        System.out.println("Introduce el primer numero entero: ");

        a = miEscaner.nextInt();
        b = 2*a;

        System.out.println("El numero introducido, "+a+" multiplicado por 2 es: "+b);

        miEscaner.close();
        



    }
}