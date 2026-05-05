import java.util.Scanner;
import java.util.Arrays;


public class PruebaParametros {
    public static void main(String[] args) {
        int a = 7;
        int[]numeros={1,2,3};
        prueba(a);
        System.out.println(a);//Cuanto vale a?
        System.out.println(Arrays.toString(numeros));      
        double [] decimales = new double[15];  
        Arrays.fill(decimales,88);
        fill(decimales);

    }
    
    public static void prueba(int a){
        //modifico el valor del parámetro, duplicando su valor y lo imprimo

        a = a+a;
        System.out.println(a);
        //numeros[300];

    }

    
}
