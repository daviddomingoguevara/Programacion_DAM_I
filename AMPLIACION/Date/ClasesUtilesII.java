import java.time.LocalDateTime;
import java.util.Scanner;

public class ClasesUtilesII {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuántos accesos se van a registrar? ");
        int n = sc.nextInt();

        // Arrays simples
        int[] ids = new int[n];
        LocalDateTime[] fechas = new LocalDateTime[n];

        // Registro de accesos
        for (int i = 0; i < n; i++) {
            System.out.print("Introduce el ID del empleado "+(i+1)+" : ");
            while (!sc.hasNextInt()) {
                System.out.println("El número introducido no es válido, vuelve a introducir un numero valido");
                System.out.print("Introduce el ID del empleado "+(i+1)+" : ");
                sc.next();
            }

            ids[i] = sc.nextInt();
            

            fechas[i] = LocalDateTime.now();
            

        }

        

        
        // Calcular accesos en las últimas 2 horas
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime haceDosHoras = ahora.minusHours(2);

        int contador = 0;
        for (int i = 0; i < n; i++) {
            if (fechas[i].isAfter(haceDosHoras)) {
                contador++;
            }
        }

        // Resultado final
        System.out.println("\nAccesos en las últimas 2 horas: " + contador);

        for (int i = 0; i < n; i++) {
            
            System.out.println("ID "+ids[i]+" introducido: " + ids[i]);

            System.out.println("Hora de acceso del id "+ids[i]+": " + fechas[i]);

        }

        sc.close();

    }
}
