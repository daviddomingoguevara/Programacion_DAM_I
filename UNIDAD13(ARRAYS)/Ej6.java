
import java.util.Scanner;

public class Ej6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce 4 numeros enteros: ");
        int[] enteros = new int[4];
        for (int i = 0; i < 4; i++) {
            enteros[i] = sc.nextInt();

        }
        int maximo = calcularMaximo(enteros);
        System.out.println("El numero máximo es: " + maximo);
    }

    public static int calcularMaximo(int[] array) {
        int max = array[0];  // Suponemos que el primero es el máximo

        for (int i = 1; i < 4; i++) {// i empieza en 1 porquie y ahemos utilizado el primer elememto
            if (array[i] > max) {//Esta parte compara cada elemento con el valor actual de max:
                max = array[i];//Si el valor del array en esa posición es mayor que el máximo actual entonces el nuevo máximo pasa a ser ese número.
            }
        }

        return max;

    }

    //--------------------------------------------------------
}
