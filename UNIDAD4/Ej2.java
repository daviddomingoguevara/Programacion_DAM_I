import java.util.Scanner;
public class Ej2 {/*Escribe un programa que reciba un número de tipo double y lo convierta explícitamente a int. Muestra ambos valores por pantalla*/
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

       
        double numeroDecimal = 4.9;//4.9 será el número que el usuario ingrese

        int numeroEntero = (int) numeroDecimal;//Hago la conversión explícita de double a int
        System.out.println("El número " + numeroDecimal + " en formato int es: " + numeroEntero);//Muestro ambos valores por pantalla

        scanner.close();//  Cierro el scanner
    }
}