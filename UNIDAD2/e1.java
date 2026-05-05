import java.util.Scanner;

public class e1{
    public static void main (String[]args){
        int numA;

        Scanner miEscaner = new Scanner(System.in);
        System.out.println("Introduce el numero : ");
        numA = miEscaner.nextInt(); 
        System.out.println("El valor introducido es: "+numA);
        miEscaner.close();



    }
}