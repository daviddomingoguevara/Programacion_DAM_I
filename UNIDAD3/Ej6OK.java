import java.util.Scanner;//importo la libreria Scanner
public class Ej6OK {
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        int num1;
        String resultado;

        System.out.println("Ingrese un numero: ");//pido un numero para posteritmente ver si es divisible enttre 5 o es par
        num1 = miescaner.nextInt();//pido un numero
        resultado = num1>=100&&num1<=200?"El numero esta dentro del rango":"El numero NO esta en el rango";//operador ternario
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner

       
    
    }
}