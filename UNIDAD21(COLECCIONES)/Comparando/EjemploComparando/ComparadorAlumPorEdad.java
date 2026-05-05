
import java.util.Comparator;

public class ComparadorAlumPorEdad implements Comparator<Alumno> {

    //al implementar la interfaz Comparator es requerido implementar el método compare:
     @Override
    public int compare(Alumno a1, Alumno a2) {
        // TODO Auto-generated method stub
        return Integer.compare(a1.getEdad(), a2.getEdad());
    }
    
}
