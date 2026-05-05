import java.time.LocalDateTime;

public abstract class Evento {

    protected String nombre;
    protected LocalDateTime fechaInicio;
    protected LocalDateTime fechaFin;

    public Evento(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public boolean estaActivo() {
        LocalDateTime ahora = LocalDateTime.now();
        return ahora.isAfter(fechaInicio) && ahora.isBefore(fechaFin);
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void mostrarDetalles();

    
}