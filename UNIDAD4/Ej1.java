//import java.util.Scanner;   
public class Ej1 {//Vamos a crear un programa que solicite al usuario un número entero(int) y lo pase a double
    public static void main(String[] args) {
    //   Scanner scanner = new Scanner(System.in);
       /*int numero;
       double numero2;*/
        

        
        int numero = 7;//7 será el número que el usuario ingrese
        

        double numero2 = (int) numero;//Hago la conversión explícita de int a double
        System.out.println("El número"+numero+" en formato double es: " + numero2);//Muestro ambos valores por pantalla

       

      //  scanner.close();//Cierro el scanner
    }
}