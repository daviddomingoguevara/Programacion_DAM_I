import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

public class Ej2 {
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<>();
        Random rand = new Random();

        // Insertar 20 números aleatorios entre 1 y 10
        for (int i = 0; i < 20; i++) {
            int num = rand.nextInt(10) + 1; // 1 a 10
            lista.add(num);
        }

        // Mostrar lista original
        System.out.println("Lista original:");
        System.out.println(lista);

        // Crear lista sin repeticiones usando HashSet
        HashSet<Integer> conjunto = new HashSet<>(lista);
        ArrayList<Integer> listaSinRepetidos = new ArrayList<>(conjunto);

        // Mostrar lista sin repetidos
        System.out.println("Lista sin elementos repetidos:");
        System.out.println(listaSinRepetidos);
    }
}
