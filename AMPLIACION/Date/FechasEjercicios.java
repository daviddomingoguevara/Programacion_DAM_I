import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FechasEjercicios {

    public static void main(String[] args) {

        // ejercicio 1
        LocalDateTime ahora = LocalDateTime.now();
        System.out.println("Fecha y hora actuales: " + ahora);

        // ejercicio 2
        LocalDateTime nacimiento = LocalDateTime.of(2007, 10, 28, 10, 30);
        System.out.println("Fecha de nacimiento: " + nacimiento);

        // ejercicio 3
        System.out.println("Antes de sumar: " + ahora);
        LocalDateTime suma = ahora.plusDays(7).plusHours(3).plusMinutes(45);
        System.out.println("Después de sumar: " + suma);

        // ejercicio 4
        LocalDateTime fechaOf = LocalDateTime.of(2024, 6, 15, 12, 0);
        LocalDateTime resta = fechaOf.minusMonths(2).minusMinutes(15);
        System.out.println("Fecha tras restar 2 meses y 15 minutos: " + resta);

        // ejercicio 5

        // ejercicio 6

        System.out.println("La fecha de nacimiento es posterior a la fecha actual: " + nacimiento.isAfter(ahora));

        // ejercicio 7
        String texto3 = "05-03-2026 08:15:30";

        // a)
        DateTimeFormatter formatterEntrada = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        LocalDateTime fechaHora = LocalDateTime.parse(texto3, formatterEntrada);

        // b. Mostrar solo la fecha en formato dd/MM/yyyy
        DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String soloFecha = fechaHora.format(formatterFecha);

        // c. Mostrar solo la hora en formato HH:mm
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm");
        String soloHora = fechaHora.format(formatterHora);

        // d. Imprimir resultados por consola
        System.out.println("Fecha completa: " + fechaHora);
        System.out.println("Solo fecha: " + soloFecha);
        System.out.println("Solo hora: " + soloHora);

        // ejercicio 8
        // 8. Crear LocalDateTime 15-3-2026 10:30
        LocalDateTime fechaModificada = LocalDateTime.of(2026, 3, 15, 10, 30);

        // a. Cambiar el año a 2030
        fechaModificada = fechaModificada.withYear(2030);

        // b. Cambiar el mes a diciembre
        fechaModificada = fechaModificada.withMonth(12);

        // c. Cambiar el día al día 1
        fechaModificada = fechaModificada.withDayOfMonth(1);

        // d. Cambiar la hora a 08:00
        fechaModificada = fechaModificada.withHour(8).withMinute(0);

        // e. Mostrar el resultado final por consola
        System.out.println("Fecha modificada final: " + fechaModificada);


        /*for (int i = 0; i < n; i++) {
            System.out.println("\nVenta " + (i + 1) + ":");
            
            // Pedir importe
            System.out.print("Importe de la venta: ");
            double importe = sc.nextDouble();
            
            while (importe <= 0) {
                System.out.print("Error: debe ser mayor a 0. Ingrese de nuevo: ");
                importe = sc.nextDouble();
            }
            total += importe;
            
            // Pedir hora
            System.out.print("Hora (0-23): ");
            int hora = sc.nextInt();
            
            while (hora < 0 || hora > 23) {
                System.out.print("Error: hora entre 0 y 23. Ingrese de nuevo: ");
                hora = sc.nextInt();
            }
            
            System.out.print("Minutos (0-59): ");
            int minutos = sc.nextInt();
            
            while (minutos < 0 || minutos > 59) {
                System.out.print("Error: minutos entre 0 y 59. Ingrese de nuevo: ");
                minutos = sc.nextInt();
            }
            
            // Crear LocalTime y verificar si es antes del mediodía
            LocalTime horaVenta = LocalTime.of(hora, minutos);
            
            if (horaVenta.isBefore(LocalTime.NOON)) {
                ventasManana++;
            }
        }
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Total vendido: " + total);
        System.out.println("Ventas antes del mediodía: " + ventasManana);
         */
    }
}
