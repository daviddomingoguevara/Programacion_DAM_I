import java.time.LocalDateTime;

public class DesafioDiario extends Evento{

    public DesafioDiario(String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        super(nombre, fechaInicio, fechaFin);
    }

    @Override
    public void mostrarDetalles() {
        // TODO Auto-generated method stub
        System.out.println("Estás realizando el desafío diario");
    }
    
}
