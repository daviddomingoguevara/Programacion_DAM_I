
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class EjemploFechas{
    public static void main(String[] args) {
        //crear una fecha con el metodo parse(), esto es, a partir de una
        //cadena de texto

        String texto = "2026-01-27T10:30:45";//formato iso-860

        LocalDateTime fechahora = LocalDateTime.parse(texto);

        System.out.println(fechahora.getDayOfWeek());

        
        //Crear fecha con formato personalizado
        String texto2 = "27/01/2026 15:40";

        //Hay que crear un objeto "formato", con el patrón personalizado
        DateTimeFormatter miformato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
        //hay que crear un objeto 'formato', con el patrón personalizado
        LocalDateTime fechahorapersonalizada = LocalDateTime.parse(texto2, miformato);

        String fechaFormateada = fechahorapersonalizada.format(miformato);

        System.out.println(fechaFormateada);

        //3. crear una fecha concreta

        LocalDateTime otraFecha = LocalDateTime.of(2026, 3, 15, 10, 30, 45);

        System.out.println(otraFecha);

        //modificar solo el año con un valor concreto
        LocalDateTime nuevaFecha = otraFecha.withYear(2027);
        System.out.println(nuevaFecha);
        System.out.println(otraFecha);
    }
}
