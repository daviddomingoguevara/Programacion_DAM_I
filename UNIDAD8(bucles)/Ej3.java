import java.util.Scanner;// Invocamos la clase Scanner

public class Ej3 {//Vamos a crear un ejercicio que haga una cuenta atrás del 1 al 10
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        for(int i=10;i>=0;i--){
            System.out.println(i);}
        scanner.close(); // Cerramos el objeto Scanner
    }
}