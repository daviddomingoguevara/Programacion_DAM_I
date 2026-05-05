import java.util.Scanner;//Invocamos la librería Scanner

public class Ej4 {//Vamos a crear un ejercicio para calcular el área de un triángulo a partir de su base y altura
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la base y altura del triángulo

        double base,altura,area; // Declaramos las variables para almacenar la base, altura y área del triángulo
        //String resultado; // Declaramos una variable para almacenar el resultado a mostrar al usuario

        System.out.print("Introduce la base del triángulo en metros: "); // Pedimos al usuario que introduzca la base del triángulo
        base = scanner.nextDouble(); // Leemos la base   
                                   //Utilizamos "double" para tener la posibilidad de introducir números decimales
        
        System.out.print("Introduce la altura del triángulo en metros: "); // Pedimos al usuario que introduzca la altura del triángulo
        altura = scanner.nextDouble(); // Leemos la altura en metros

        /*A partir de la siguiente ecuación podemos sacar el área del triángulo =
        area = (base*altura)/2*/

        area = (base*altura)/2;//Saacamos el área del triángulo
        System.out.println("El área del triángulo son: "+area+" metros cuadrados"); // Mostramos el área del triángulo en metros cuadrados

         scanner.close(); // Cerramos el objeto Scanner
    }
}