import java.time.LocalDateTime;
import java.util.Scanner;

public class ControlVentasDiarias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número de ventas del día: ");
        int n = sc.nextInt();

        double total = 0;
        int ventasManana = 0;
        LocalDateTime[] horaVenta = new LocalDateTime[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Introduce el precio del articulo nº"+(i+1)+":");
            while (!sc.hasNextDouble()) {
                System.out.println("El importe introducido no es válido, vuelve a introducir un numero valido");
                System.out.print("Introduce el precio del articulo nº"+(i+1)+":");
                sc.next();
            }

            total += total;

            System.out.println("Recaudacion"+total);
        }
        

        sc.close();
    }
}