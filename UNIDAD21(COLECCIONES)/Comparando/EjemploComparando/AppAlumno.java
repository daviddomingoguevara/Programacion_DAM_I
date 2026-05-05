
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppAlumno {
    public static void main(String[] args) {
        List<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("Bernardo", 25));
        alumnos.add(new Alumno("Ana", 30));
        alumnos.add(new Alumno("Luis", 20));

        System.out.println("Alumnos original: "+alumnos);

        //Ordenamos por 'orden natural' (prederteminado)
        Collections.sort(alumnos);
        System.out.println("Alumnos ordenado por nombre "+alumnos);

        // ordenamos por el otro criterio (adicional), por edad
        Collections.sort(alumnos, new ComparadorAlumPorEdad());
        System.out.println("Alumnos ordenados por edad: "+alumnos);
        
    }
}
