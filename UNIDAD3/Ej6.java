import java.util.Scanner;//importo la libreria Scanner
public class Ej6 {  
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        int num1;
        String resultado;

        System.out.println("Ingrese un numero: ");//pido un numero para posteritmente ver si es divisible enttre 5 o es par
        num1 = miescaner.nextInt();//pido un numero
        resultado = num1%5==0 && num1%2==0?"El numero es divisible entre 5 y es par":num1%5==0 && num1%2!=0?"El numero es divisible entre 5 y es impar":num1%5!=0 && num1%2==0?"El numero NO es divisible entre 5 y es par":"El numero NO es divisible entre 5 y es impar";//operador ternario
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner

       
    
    }
}
