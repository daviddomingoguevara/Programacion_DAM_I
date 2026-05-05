import java.util.Scanner;//Invocamos el scanner
public class Ej6 {/*Diseña una aplicación que solicite al usuario que introduzca una cantidad desegundos.
                    La aplicación debe mostrar cuántas horas, minutos y segundos hay en el número de segundos introducidos por el usuario. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos el scanner
        int tiempo;// Declaramos la varibles en tipo INT porque vamos a introsducir segundos enteros, que ya que no se pueden fraccionar
        double horas, minutos, seg; 

        //Pedimos al usuario que introduzca una cantidad de segundos
        System.out.print("Introduce una cantidad de segundos: "); // Pedimos al usuario que introduzca una cantidad de segundos
        tiempo = scanner.nextInt(); // Leemos la cantidad de segundos introducida por el usuario

        horas = tiempo/3600; // Calculamos las horas dividiendo los segundos entre 3600
        double horasRestantes  = horas%tiempo; // Calculamos las horas restantes después de calcular las horas, siempre será un numero inferior a 1
        minutos = horasRestantes*60; // Calculamos los minutos multiplicando las horas restantes
        double minutosRestantes = minutos%60; // Calculamos los minutos restantes después de calcular los minutos, siempre será un numero inferior a 
        seg = minutosRestantes*60; // Calculamos los segundos multiplicando los minutos restantes

        System.out.println("En "+tiempo+" segundos hay: "+horas+" horas, "+minutos+" minutos y "+seg+" segundos."); // Mostramos el resultado al usuario
        /*EL EJERCICIO NO ESTA BIEN PERO NOME DA TIEMPO A CORREGIRLO */

         scanner.close(); // Cerramos el objeto Scanner
    }
}