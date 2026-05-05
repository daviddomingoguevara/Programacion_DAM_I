import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;


public class Ej16  {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        Random aleatorio = new Random();
        int enteros[]= new int[10];

        for(int i=0;  i<enteros.length; i++){
            enteros[i]=aleatorio.nextInt(101);
        }

        // Ordenar los arrays
        Arrays.sort(enteros);
        System.out.println("Array original: ");
        System.out.println(Arrays.toString(enteros));

        System.out.println("Añade un numro entre el 1 y el 100: ");
        int num = sc.nextInt();

        int resultado[] = nuevoArray(enteros, num);

        System.out.println("El array con el numero añadido y ordenado es así: ");
        System.out.println(Arrays.toString(resultado));
    }

    public static int[] nuevoArray(int[] array, int num) {
        int[]nuevo = new int[array.length+1];
        int contador =0;
        while(array[contador]<num){
            nuevo[contador]=array[contador];
            contador++;
        }
        nuevo[contador]=num;
        System.arraycopy(array, contador, nuevo, contador+1, nuevo.length-contador-1);


        return nuevo;
    }
}
