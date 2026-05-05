import java.util.Scanner;
public class Ej9 {//Vamos a crear un programa en el que introducimo un caracter por teclado y el programa nos diga si es una letra mayúscula, una letra minúscula, un número o un símbolo.
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        char caracter;//defino variable
        String resultado;

        System.out.println("Ingrese una caracter: ");//pido un caracter
        caracter = miescaner.next().charAt(0);//pido un numero

        resultado = Character.isUpperCase(caracter)?"El caracter está escrito en Mayúsculas":"El caracter está escrito en Minúsculas";//metodo para saber si es mayuscula
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
        
    
    }
}