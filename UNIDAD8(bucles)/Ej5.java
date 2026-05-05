import java.util.Scanner;

public class Ej5{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner
        int edad = 0;
        
        System.out.println("Introduce una edad valida para el  niño ");
        edad = scanner.nextInt();
        
        while (edad!=-1){
            System.out.println("Introduce la edad del niño ");
            edad = scanner.nextInt();
            

        }

        System.out.println("Todas las edades han sido introducidas");
        scanner.close();
    }

}