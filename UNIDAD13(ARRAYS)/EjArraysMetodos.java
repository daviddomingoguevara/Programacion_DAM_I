import java.util.Scanner;
import java.util.Arrays;


public class EjArraysMetodos {
    public static void main(String[] args) {
        
        int[]numeros;

        int []numeros2= {23,32,34,54};
        int []numeros3= {43,65,34,98, 66};

        //para comparar arrays utilizamos equals
        if(Arrays.equals(numeros2, numeros3)){
            System.out.println("Son iguales.");

        } else{
            System.out.println("Son difenrentes.");
        }
        
        Arrays.sort(numeros3);
    
        System.out.println(Arrays.toString(numeros3));

        int[] copiaNumeros3;
        copiaNumeros3=Arrays.copyOf(numeros3, 7);

        System.out.println(Arrays.toString(numeros3));
        System.out.println(Arrays.toString(copiaNumeros3));
    } 

}
