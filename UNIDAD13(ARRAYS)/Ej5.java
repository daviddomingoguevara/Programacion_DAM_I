import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce cuantos numeros deseas introducir: ");
        int cantidad = sc.nextInt();
        int[]enteros = new int[cantidad];
        for(int i = cantidad-1; i>=0; i--){
            System.out.println("Introduce un numero entero: ");
            enteros[i] = sc.nextInt();

        }

        for (int n: enteros){
            System.out.println(n);
        }
    }
    
}
