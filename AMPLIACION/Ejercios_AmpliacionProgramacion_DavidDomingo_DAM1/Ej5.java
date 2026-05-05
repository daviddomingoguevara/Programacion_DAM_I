import java.util.Scanner;//Invocamos el scanner

public class Ej5 {/*Vamos a crear un ejercicio crea un programa que pida los coeficientes a, b y c, así como el valor de x, y calcula para calcular el  valor correspondiente de y
     a través de la fórmula y = ax^2 + bx + c. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner 
        double a,b,c,x,y; // Declaramos las variables a,b,c,x e y
        //String resultado; // Declaramos una variable para emitir el resultado al usuario

        //Primero pediremos los valores de "a" "b" y "c".
        System.out.print("Introduce el valor de a: "); // Pedimos al usuario que introduzca el valor de a
        a = scanner.nextDouble(); // Leemos el valor de a
        System.out.print("Introduce el valor de b: "); // Pedimos al usuario que introduzca el valor de b
        b = scanner.nextDouble(); // Leemos el valor de b
        System.out.print("Introduce el valor de c: "); // Pedimos al usuario que introduzca el valor de c
        c = scanner.nextDouble(); // Leemos el valor de c

        //Ahora pedimos el valor de la incógnita "x"
        System.out.print("Introduce el valor de x: "); // Pedimos al usuario que introduzca el valor de x
        x = scanner.nextDouble(); // Leemos el valor de x

        /*A partir de la siguiente ecuación podemos sacar el valor de y: y = ax^2 + bx + c. */
        y = (a*(x*x)+b*x+c); // Sacamos el valor de y

        System.out.println("El valor de la incógnita y es: "+y);

         scanner.close(); // Cerramos el objeto Scanner
    }
}