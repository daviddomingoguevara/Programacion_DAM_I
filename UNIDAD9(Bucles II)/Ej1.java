import java.util.Scanner;// Invocamos la clase Scanner

public class Ej1 {//Vamos a crear un ejercicio 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce un numero entero, el programa evaluará si es par, si es positivo y su cuadrado.");
        int num;
        boolean par,positivo;
        num =999;//lo hacemos para que el programa empiece

        while (num!=0){//Si es 0; el programa fializará
                
            System.out.println("Introduce un numero: ");
            num = scanner.nextInt();
            
            par = (num % 2 ==0 ); //Si es divisible entre 2, sera par
                                //Si es par, será true
            positivo = (num >0 ); //Si es mayor que 0, el nuemro será positivo
                                //Si es positivo, marcará true
            int cuadrado = num*num;                    
            System.out.println("El numero es par: "+par);
            System.out.println("El numero es positivo: "+positivo);
            System.out.println("El cuadrado del numero es: "+cuadrado);

        
        


        } 
        scanner.close(); // Cerramos el objeto Scanner
        System.out.println("programa finalizado");
    }
}