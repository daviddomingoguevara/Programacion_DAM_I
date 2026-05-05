import java.time.LocalDateTime;

public class DesafioDiario extends Evento implements Recompensa, Participante{

    public DesafioDiario(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin, Personaje personaje) {
        super(nombre, fechaInicio, fechaFin, personaje);
    }

    

    @Override
    public void mostrarDetalles() {
        // TODO Auto-generated method stub
        System.out.println("Estás realizando el desafío diario");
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
    public void personajeSeleccionado(Personaje p) {
        // TODO Auto-generated method stub
        System.out.println("El personaje seleccionado es: "+p);
    }



    @Override
    public void otorgarRecompensa(Personaje p) {
        // TODO Auto-generated method stub
        System.out.println("Recompensa obtenida: 500 monedas");
    }

    @Override
    public String getNombre(){
        return nombre;

    }

    @Override
    public void iniciarParticipante() {
        // TODO Auto-generated method stub
        System.out.println("El personaje inicia el Desafío Diario");
    }
    
}
