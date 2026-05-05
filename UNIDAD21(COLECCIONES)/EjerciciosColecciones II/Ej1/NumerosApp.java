
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class NumerosApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        int num;

        // Entrada de datos
        System.out.println("Introduce números enteros no negativos (-1 para terminar):");
        do {
            while (!sc.hasNextInt()) {
                System.out.println("El número introducido no es válido");
                sc.next();
            }
            num = sc.nextInt();
            if (num != -1) {
                numeros.add(num);
            }
        } while (num != -1);

        // Mostrar colección
        System.out.println("Colección completa:");
        System.out.println(numeros);

        // Mostrar números pares usando iterador
        System.out.println("Números pares:");
        Iterator<Integer> it = numeros.iterator();
        while (it.hasNext()) {
            int n = it.next();
            if (n % 2 == 0) {
                System.out.println(n + " ");
            }
        }

        // Eliminar múltiplos de 3 usando iterador
        Iterator<Integer> it2 = numeros.iterator();
        while (it2.hasNext()) {
            int n = it2.next();
            if (n % 3 == 0) {
                it2.remove();
            }
        }

        System.out.println("Colección sin múltiplos de 3:");
        System.out.println(numeros);

        sc.close();
    }
}
