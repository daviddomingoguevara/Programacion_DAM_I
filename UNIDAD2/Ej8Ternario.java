import java.util.Scanner;

public class Ej8Ternario{
    public static void main(String[]args){
       int edad;
       String resultado;



        Scanner miEscaner = new Scanner(System.in);//Creamos el objeto Scanner para leer la entrada del usuario

        System.out.println("Introduce tu edad: ");//Solicitamos al usuario que ingrese su edad

        edad  = miEscaner.nextInt();

        resultado= edad>=18?"eres mayor de edad":"No eres menor de edad";// Operador ternario para determinar si es mayor o menor de edad18

        System.out.println(resultado);//Mostramos el resultado al usuario

        
         
        miEscaner.close();//Terminamos el uso del escáner

    }

}