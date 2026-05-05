import java.util.Scanner;

public class Ej6{
    public static void main(String[]args){
        int añoActual;
        int anoNacimiento;
        int edad; 

        Scanner miEscaner = new Scanner(System.in);
        
        System.out.println("Introduce el año actul: ");

        añoActual= miEscaner.nextInt();

        System.out.println("Introduce tu año de nacimiento: ");

        anoNacimiento = miEscaner.nextInt();

        edad = añoActual- anoNacimiento;

        System.out.println("La edad del sujeto es: "+edad);

        miEscaner.close();









        

        
       
    }   
}