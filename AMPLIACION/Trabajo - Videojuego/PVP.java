import java.time.LocalDateTime;

public class PVP extends Evento{

    public PVP(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        super(nombre, fechaInicio, fechaFin);
    }

    @Override
    public void mostrarDetalles() {
        // TODO Auto-generated method stub
        System.out.println("Esto es un torneo PVP");
    }
}
