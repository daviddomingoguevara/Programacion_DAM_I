import java.util.Scanner;

public class MaxConEscaner{
    public static void main (String[]args){
        int a;
        int b;
        int maximo ;

        //Crear escaner para recogida de datos del usuario
        Scanner miEscaner = new Scanner(System.in);

        System.out.println("Introduce el primer numero entero: ");

        a = miEscaner.nextInt();// espera a que el usuariio introduzca un valor y pulse "ENter"
                                //EL valor se almacenará en "a"

        System.out.println("Introduce el segundo numero entero: ");

        b = miEscaner.nextInt();// espera a que el usuariio introduzca un valor y pulse "ENter"
                                //EL valor se almacenará en "b"                        

        //Para calcular el máximo entre los nuemros se utiliza el matodo max de la clase Math
        maximo = Math.max(a, b);

        System.out.println("El máximo es: "+maximo);    
    }
}