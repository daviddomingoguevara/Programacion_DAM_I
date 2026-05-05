import java.util.Comparator;

public class ComparadorEventoPorIntensidad implements Comparator<EventoClimatico> {

    @Override
    public int compare(EventoClimatico e1, EventoClimatico e2) {

        int resultado = Integer.compare(e2.getIntensidad(), e1.getIntensidad());

        //si es 0, es decir, la intensidad es igual, filtramos además por tipo
        if (resultado == 0) {
            resultado = e1.getTipo().compareTo(e2.getTipo());
        }

        return resultado;
    }
}