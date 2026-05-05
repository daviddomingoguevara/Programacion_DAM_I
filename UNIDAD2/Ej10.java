import java.util.Scanner;//Importamos la clase Scanner para leer la entrada del usuario

public class Ej10 {
    public static void main(String[] args) {
       
        boolean resultado;
       
        Scanner scanner = new Scanner(System.in);//Creamos un objeto Scanner para leer la entrada del usuario

       
        System.out.print("Ingrese un número entero positivo: ");//Solicitamos al usuario que ingrese un número entero positivo
        int numero = scanner.nextInt();
        resultado = (numero %2 ==0);//Si el número es par, el resultado será true, en caso contrario será false.

        System.out.println("El número es par: " + resultado);//Mostramos el resultado al usuario
        scanner.close();//Cerramos el objeto Scanner para liberar recursos
        }

    
}
