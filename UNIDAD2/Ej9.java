import java.util.Scanner;

public class Ej9{
    public static void main(String[]args){
        final double pi = 3.141359;//A través de esta línea declaramos una constante llamada pi y le asignamos el valor de 3.141359 que no variará nunca.
        double radio;
        Scanner miEscaner = new Scanner(System.in);


        System.out.println("Introduce el valor del radio: ");//Solicitamos al usuario que introduzca el valor del radio.

        radio = miEscaner.nextInt();//Leemos el valor del radio introducido por el usuario.

        double longitud = 2*pi*radio;//Declaramos una variable llamada longitud y le asignamos el valor de 2*pi*radio. En este caso pi es una constante.
        double area= pi*radio*radio;//Declaramos una variable llamada area y le asignamos el valor de pi*radio*radio. En este caso pi es una constante.
        System.out.println("La longitud de la circunferencia es: "+longitud);//Mostramos el valor de la longitud de la circunferencia.  
        System.out.println("El área del círculo es: "+area);//Mostramos el valor del área del círculo.
       

         
        miEscaner.close();//Terminamos el uso del escáner

    }

}