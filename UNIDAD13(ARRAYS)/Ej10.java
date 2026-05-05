import java.util.Arrays;
import java.util.Scanner;

public class Ej10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Array que contiene los nombres de los meses en orden
        String[] meses = {
            "enero", "febrero", "marzo", "abril", "mayo", "junio", 
            "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"
        };

        // Array que contiene los días de cada mes correspondiente (excepto febrero, que tiene 28 o 29)
        int[] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Solicitar al usuario que ingrese el nombre de un mes
        System.out.println("Introduce un mes del año: ");
        String mesIngresado = scanner.nextLine().toLowerCase();  // Convertir a minúsculas y quitar espacios

        // Buscar el mes en el array 'meses' y obtener su índice
        int indiceMes = -1;
        for (int i = 0; i < meses.length; i++) {
            if (meses[i].equals(mesIngresado)) {
                indiceMes = i;
                break;
            }
        }

        // Verificar si el mes es válido y mostrar el número de días
        if (indiceMes != -1) {
            System.out.println("El mes de " + meses[indiceMes] + " tiene " + dias[indiceMes] + " días.");
        } else {
            System.out.println("Mes no válido. Por favor, ingresa un mes válido.");
        }

        scanner.close(); 
    }
}
