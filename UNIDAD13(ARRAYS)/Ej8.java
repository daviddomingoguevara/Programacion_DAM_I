import java.util.Arrays;
import java.util.Random;

public class Ej8 {

    public static void main(String[] args) {
        int[] resultado = rellenaPares(10, 50);

        System.out.println("Array generado:");
        System.out.println(Arrays.toString(resultado));
    }

    public static int[] rellenaPares(int longitud, int fin) {

        Random rand = new Random();
        int[] pares = new int[longitud];

        // Determinar el límite superior par
        int maxPar = (fin % 2 == 0) ? fin : fin - 1;

        for (int i = 0; i < longitud; i++) {
            // Generar número par directamente
            int numPar = 2 + 2 * rand.nextInt(maxPar / 2);
            pares[i] = numPar;
        }

        // Ordenar antes de devolver
        Arrays.sort(pares);
       
        return pares;
    }
}
