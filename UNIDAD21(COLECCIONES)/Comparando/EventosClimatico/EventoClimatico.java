import java.time.LocalDate;

public class EventoClimatico implements Comparable<EventoClimatico> {

    private String tipo; // tormenta, nevada, ola de calor...
    private LocalDate fecha;
    private int intensidad; // 1 a 10

    public EventoClimatico(String tipo, LocalDate fecha, int intensidad) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.intensidad = intensidad;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getIntensidad() {
        return intensidad;
    }

    @Override
    public int compareTo(EventoClimatico otro) {
        return this.fecha.compareTo(otro.fecha);
    }

    @Override
    public String toString() {
        return "EventoClimatico [tipo=" + tipo + ", fecha=" + fecha + ", intensidad=" + intensidad + "]";
    }

   
}