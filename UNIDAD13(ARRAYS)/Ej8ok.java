import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ej8ok {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.println("Introduce la longitud del nuevo array: ");
        int longitud= sc.nextInt();

        System.out.println("Introduce la longitud maxima del nuevo array: ");
        int fin= sc.nextInt();

        int[]resultado = rellenaPares(longitud, fin);

        
        Arrays.sort(resultado);
        System.out.println("Array ordenado: ");
        System.out.println(Arrays.toString(resultado));
    }

    public static int[]rellenaPares(int longitud, int fin){
        Random random = new Random();

        int[]nuevo= new int[longitud];

        for(int i=0;  i<longitud; i++){
            nuevo[i]=random.nextInt(fin+1);
            if (nuevo[i]%2!=0){
                nuevo[i]=nuevo[i]-1;
            }
        }

        int contador = longitud;
       
        return nuevo;

    }
    
}
