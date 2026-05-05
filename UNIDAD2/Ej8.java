import java.util.Scanner;

public class Ej8{
    public static void main(String[]args){
       int edad;
       boolean res;



        Scanner miEscaner = new Scanner(System.in);

        System.out.println("Introduce tu edad: ");

        edad  = miEscaner.nextInt();

        //A través de una expresión relacional comprobamos si la edad es mayor o igual a 18. De esta manera determinamos si el sujeto es adulto o no.
        res = (edad >= 18); //Si la edad es mayor o igual a 18, el resultado será true, en caso contrario será false.

        System.out.println("mayor de edad : "+res);
         
        miEscaner.close();//Terminamos el uso del escáner

    }

}