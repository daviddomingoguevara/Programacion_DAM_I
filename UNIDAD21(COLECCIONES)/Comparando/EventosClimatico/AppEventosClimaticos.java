
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class AppEventosClimaticos {
    public static void main(String[] args) {
        ArrayList<EventoClimatico> eventoClimaticos = new ArrayList<>();

        eventoClimaticos.add(new EventoClimatico("Nevada", LocalDate.now(), 8));
        eventoClimaticos.add(new EventoClimatico("Tormenta", LocalDate.of(2025, 10, 3), 10));
        eventoClimaticos.add(new EventoClimatico("Ola de calor", LocalDate.of(2026, 1, 2), 10));

        Collections.sort(eventoClimaticos);
        System.out.println("Eventos ordenados por fecha: "+eventoClimaticos);


        //Ordenados por fecha
        Collections.sort(eventoClimaticos, new ComparadorEventoPorIntensidad());
        System.out.println("Ordenados por intensidad y luego por tipo: "+eventoClimaticos);



        

    }
}
