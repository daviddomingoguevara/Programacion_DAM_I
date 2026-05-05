
import java.time.LocalDateTime;

public abstract class Evento {
    protected String nombre;
    protected LocalDateTime fechaInicio;
    protected LocalDateTime fechaFin;
    protected Personaje personaje;

    public Evento(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin, Personaje personaje) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.personaje = personaje;
    }
    // Getter que devuelve nombre del evento
    public String getNombre() {
        return nombre;
    }
    // no depende de un objeto concreto, solo se le llama
    static void reglamentoGeneral() {
        System.out.println("Todos los jugadores deben respetar el juego limpio");
    }
    // hay que sobreescribirlo
    public abstract void mostrarDetalles();

    public abstract boolean estaActivo();

    public abstract void personajeSeleccionado(Personaje p);

    @Override
    public String toString() {
        return "Evento [nombre=" + nombre + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + "]";
    }

    public Personaje getPersonaje() {
        return personaje;
    }

}
