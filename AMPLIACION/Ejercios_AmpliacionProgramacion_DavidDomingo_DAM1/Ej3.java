import java.util.Scanner;// Invocamos la clase Scanner

public class Ej3 {//Vamos a crear un ejercicio en el que a partir de dos numeros "n" y "m" debemos calcular cuantos numeros hay que añadir a "n" para que sea múltiplo de "m"
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
  
        int n,m,resto; // Declaramos una variable para almacenar n y m
        String resultado;//Declaramos esta variable para determinar el resultado a mostrar al usuario

        System.out.print("Introduce n: "); // Pedimos al usuario que introduzca n
        n = scanner.nextInt(); // Leemos el número introducido por el usuario

        System.out.print("Introduce m: "); // Pedimos al usuario que introduzca m
        m = scanner.nextInt(); // Leemos el número introducido por el usuario
                                 //Al utilizar "Int" estamos indicando que el valor que podemos utilizar es un número entero

        
         resto = n%m; // Calculamos el resto de la división de n entre m
         System.out.println("El resto de dividir "+n+" entre "+m+" es: "+resto); // Mostramos el resto del n entre m

        /*Para este ejercicio debemos restar el resto para que sea n sea múltiplo de m */

        resultado = resto==0?"El resto es 0 y por tanto ya es múltiplo":+n+" NO es múltiplo de "+m+", Para que "+n+" sea múltiplo de "+m+" hay que restarle a "+n+": "+(resto)+" unidades. Ahora, "+(n-resto)+" si es divisible entre "+m; // Calculamos cuantos números hay que restarle a n para que n sea múltiplo de m
        System.out.println(resultado);

        

         scanner.close(); // Cerramos el objeto Scanner
    }
}
