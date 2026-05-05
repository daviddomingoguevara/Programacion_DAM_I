import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class Ej18 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        Random aleatorio = new Random();
        int enteros[]= new int[10];

        for(int i=0;  i<enteros.length; i++){
            enteros[i]=aleatorio.nextInt(101);//aleatorios hastra el n 100
        }
        // Ordenar los arrays
        Arrays.sort(enteros);
        System.out.println("Array original: ");
        System.out.println(Arrays.toString(enteros));

        System.out.println("Añade que valor eliminar: ");
        int num = sc.nextInt();

        int resultado []= eliminarValor(enteros, num);
        System.out.println(Arrays.toString(resultado));
        
    }    

    public static int[] eliminarValor(int[]t, int valor){
        int[]nuevo = new int[t.length-1];
        int contador =0;
        while(t[contador]!=valor){
            nuevo[contador]=t[contador];
            contador++;
        }
        System.arraycopy(t, contador+1, nuevo, contador, nuevo.length-contador);


        return nuevo;
    }
}

