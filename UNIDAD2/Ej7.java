import java.util.Scanner;

public class Ej7{
    public static void main(String[]args){
        int a;
        int b;
        double c;

        Scanner miEscaner = new Scanner(System.in);

        System.out.println("Introduce la primera nota entera: ");

        a = miEscaner.nextInt();

        System.out.println("Introduce la segunda nota entera: ");

        b = miEscaner.nextInt();

        c = (a+b)/2.0;

        System.out.println("La nota media es: "+c);


    

        miEscaner.close();
    }
}