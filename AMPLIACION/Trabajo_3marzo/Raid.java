import java.time.LocalDateTime;

public class Raid extends Evento implements Participante{

    

    public Raid(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin, Personaje personaje) {
        super(nombre, fechaInicio, fechaFin, personaje);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void mostrarDetalles() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean estaActivo() {
        // TODO Auto-generated method stub
        LocalDateTime ahora = LocalDateTime.now();
        if (ahora.isAfter(fechaInicio) && ahora.isBefore(fechaFin)) {
            return true;
        } else {
            return false;
        }

    }

    @Override
    public void iniciarParticipante() {
        // TODO Auto-generated method stub
        System.out.println("El participante ha decidido participar en una raid");
    }

    @Override
    public void personajeSeleccionado(Personaje p) {
        // TODO Auto-generated method stub
        System.out.println("El personaje seleccionado es: "+p);
    }
    // Getter - leer el nombre del objeto sin acceder directamente al atributo (protected)
    @Override
    public String getNombre(){
        return nombre;
    }

}
