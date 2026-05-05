
import java.util.Scanner;

public class Ej1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sumatorio = 0;



        for (int i =1; i<=7; i++) {
            System.out.print("Introduce la nota " +i+" : ");
            //double nota = sc.nextDouble();
            sumatorio += sc.nextDouble();
        }

        // Calcular media usando la función
        double media = calcularMedia(sumatorio, 7);

        // Mostrar resultado
        System.out.println(media);

        sc.close();
    }
    // Función que calcula la media de dos números
    public static double calcularMedia(double suma, int numNotas) {
        if (numNotas>0) {
            return suma / numNotas;
        }else
            return -1;
    }
}

