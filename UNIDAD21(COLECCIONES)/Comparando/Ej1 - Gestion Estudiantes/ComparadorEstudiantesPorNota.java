
import java.util.Comparator;

public class ComparadorEstudiantesPorNota implements Comparator<Estudiante> {

    //al implementar la interfaz Comparator es requerido implementar el método compare:
    @Override
    public int compare(Estudiante o1, Estudiante o2) {
        // TODO Auto-generated method stub
        return Double.compare( o2.getNota(),  o1.getNota());
    }

}
