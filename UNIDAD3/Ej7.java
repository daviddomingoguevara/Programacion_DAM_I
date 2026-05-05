import java.util.Scanner;
public class Ej7 {
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        int num1;
        String resultado;

        System.out.println("Ingrese un numero: ");//pido un numero para posteritmente ver si es divisible enttre 5 o es par
        num1 = miescaner.nextInt();//pido un numero
        resultado = num1%3.0==0&&num1%7.0==0?"El numero es multiplo de 3 y ADEMÁS multiplo de 7":num1%7.0==0&&num1%3.0!=0?"El numero es multiplo de 7 pero NO multiplo de 3":num1%7.0!=0&&num1%3.0==0?"El numero es multiplo de 3 pero NO es multiplo de 7":"El numero NO es ni multiplo de 7 ni es multiplo de 3";//operador ternario
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
    
    }
}