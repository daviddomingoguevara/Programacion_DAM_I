import java.util.Scanner;
public class Ej10 {//Vamos a crear un programa en el que introducimos dos frases por teclado y el programa nos diga si son iguales o no.
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        String frase1, frase2;
        String resultado;

        System.out.println("Ingrese la primera frase: ");
        frase1 = miescaner.nextLine();//Solicito la primera frase

        System.out.println("Ingrese la segunda frase: ");
        frase2 = miescaner.nextLine();//Solicito la segunda frase

        resultado = frase1.equals(frase2)?"Las cadenas son iguales":"Las cadenas son diferentes";//Utilizamos este metodo para comparar si las cadenas son iguales
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
    
    }
    
}