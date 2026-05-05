
import java.util.Scanner;
import java.util.Arrays;

public class Ej7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int ceros =0;
        int positivos=0;
        int negativos=0;
        int contNeg=0;
        int contPosit=0;
        
        

        System.out.println("Introduce una cantidad de numeros : ");
        int nums = sc.nextInt();
        int[] numeros = new int[nums];

        for(int i =0; i<nums; i++){
            System.out.println("Introduce un numero entero: ");
            numeros[i] = sc.nextInt();
        }

        //bucle for-each
        for(int prueba: numeros){
            if(prueba==0){
                ceros++;
            } else if(prueba<0){
                negativos += prueba;
                contNeg++;
            }else {
                positivos += prueba;
                contPosit++;
            }

        }
        System.out.println("El numero de ceros es: "+ceros);
        System.out.println("La media de los positivos es: "+positivos/contPosit);
        System.out.println("La media de los negativos es: "+negativos/contNeg);
    }
}
