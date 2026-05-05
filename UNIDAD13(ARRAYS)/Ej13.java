import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ej13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la longitud del array: ");
        int longitud = sc.nextInt();

        System.out.print("Introduce el valor fin (>= longitud*2): ");//esto es para poder elegir pares sin repetir
        int fin = sc.nextInt();

        if (fin < longitud * 2) {
            System.out.println("ERROR: El valor de 'fin' debe ser mayor o igual a longitud * 2.");
            return;//si llega aquí se acaba el
        }

        //llmamos a la funcion
        int[] resultado = rellenaPares(longitud, fin);

        System.out.println("Array generado:");
        System.out.println(Arrays.toString(resultado));
    }

    
    public static int[] rellenaPares(int longitud, int fin) {

        Random rnd = new Random();
        int[] array = new int[longitud];
        int contador = 0;

        while (contador < longitud) {
            int num = rnd.nextInt(fin / 2) * 2; // par entre 0 y fin
            //dividimos entre 2 y luego multiplicar para que en caso de ser un numero impar se convierta en par truncándose
            if (num < 2) num = 2;
            if (num > fin) continue;

            // Comprobar duplicado 
            boolean repetido = false;
            for (int i = 0; i < contador; i++) {
                if (array[i] == num) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                array[contador] = num;
                contador++;
            }
        }

        // Ordenar el array
        Arrays.sort(array);

        return array;
    }
}
