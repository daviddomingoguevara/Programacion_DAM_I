import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;


public class Ej17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.println("Introduce la longitud del array deseado: ");
        int n =sc.nextInt();
        int enteros[]= new int[n];

        for(int i=0;  i<enteros.length; i++){
            enteros[i]=aleatorio.nextInt(101);
        }
        Arrays.sort(enteros);
        System.out.println("Array original: ");
        System.out.println(Arrays.toString(enteros));

        System.out.println("Introduce el valor del que se desean eliminar los valores superiores: ");
        int valor =sc.nextInt();

        int resultado[] = eliminaMayores(enteros, valor);
        System.out.println("El array 'cortado' es así: ");
        System.out.println(Arrays.toString(resultado));

    }

    public static int[] eliminaMayores(int t[], int valor){
        int contador=0;
        while(t[contador]<=valor){
            contador++;
        }
        int a[] = Arrays.copyOfRange(t, 0, contador);
        return a;
    }
    
}
