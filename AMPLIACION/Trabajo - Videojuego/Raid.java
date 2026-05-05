import java.time.LocalDateTime;

public class Raid extends Evento{

    public Raid(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        super(nombre, fechaInicio, fechaFin);
    }

    @Override
    public void mostrarDetalles() {
        // TODO Auto-generated method stub
        System.out.println("Esto es una raid al jefe final");
        
    }

}
