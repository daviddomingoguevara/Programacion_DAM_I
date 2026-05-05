import java.util.Scanner;
public class Ej6{//Escribe un programa que solicite al usuario las longitudes de los tres lados de un triángulo (a, b, c), y que determine qué tipo de triángulo es:
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce la longitud del lado a");
        double a = scan.nextDouble();

        System.out.println("Introduce la longitud del lado b");
        double b = scan.nextDouble();

        System.out.println("Introduce la longitud del lado c");
        double c = scan.nextDouble();

        if (a == b && b == c){
            System.out.println("El triángulo es equilátero.");
        } else if (a == b || a == c || b == c){
            System.out.println("El triángulo es isósceles.");
        } else {
            System.out.println("El triángulo es escaleno.");
        }
        scan.close();
    }

}