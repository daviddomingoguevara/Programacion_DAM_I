import java.util.Scanner;// Invocamos la clase Scanner

public class Ej2 {//Diseña un programa que solicite un número entre 0 y 10 y a continuaciónimprima la tabla de multiplicar de dicho número.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce el numero del que elaborar la tabla de multiplicar");
        int num = scanner.nextInt();

        while (num>10||num<0){//si el nuemro no esta wntre uno y diez vuleve a pedir el numero
        System.out.println("Error.Introduce el nuemro de nuevo");
            num = scanner.nextInt();
        }    
        for(int i=0;i<11;i++){
            int resultado = num*i;
            System.out.println(+num+"*"+i+"="+resultado);
         }
        scanner.close(); // Cerramos el objeto Scanner
    }
}