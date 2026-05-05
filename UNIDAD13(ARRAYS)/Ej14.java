import java.util.Scanner;
import java.util.Arrays;

public class Ej14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = {4, 2, 7, 4, 2, 9, 7, 1, 2};

        int[] sinDuplicados = eliminaDuplicados(original);

        System.out.println("Array original:");
        System.out.println(Arrays.toString(original));

        System.out.println("Array sin duplicados:");
        System.out.println(Arrays.toString(sinDuplicados));
    }

  
    public static int[] eliminaDuplicados(int[] array) {
        int contador = 0;  
        int[] temp = new int[array.length];                   // cuántos elementos únicos llevamos

        for (int i = 0; i < array.length; i++) {

            int num = array[i];
            boolean repetido = false;

            // comprobar si ya está en temp
            for (int j = 0; j < contador; j++) {
                if (temp[j] == num) {
                    repetido = true;
                    break;
                }
            }

            // si no está repetido, añadirlo
            if (!repetido) {
                temp[contador] = num;
                contador++;
            }
        }

        // crear array del tamaño exacto
        int[] resultado = new int[contador];
        for (int i = 0; i < contador; i++) {
            resultado[i] = temp[i];
        }

        return resultado;
    }
  

}
