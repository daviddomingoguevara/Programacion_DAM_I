import java.util.Scanner;
public class Ej4 {
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        int num1;
        String resultado;

        System.out.println("Ingrese un numero: ");//pido un numero para posteritmente ver si es divisible enttre 5 o es par
        num1 = miescaner.nextInt();//pido un numero
        resultado = num1%2.0==0&&num1%5.0==0?"El numero es par y ADEMÁS divisible entre 5":num1%2.0==0&&num1%5.0!=2?"El numero es par pero NO divisible entre 5":num1%2.0!=0&&num1%5.0==0?"El numero es divisible entre 5 pero NO es par":"El numero NO es ni par ni divisible entre 5";//operador ternario
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
    
    }
}