
import java.util.ArrayList;
import java.util.Collections;

public class GestionEstudiantes {

    public static void agregarEstudiante(ArrayList<Estudiante> listaEstudiantes, Estudiante e)
            throws NotaInvalidaException {

        if (e.getNota() < 0 || e.getNota() > 10) {
            throw new NotaInvalidaException(
                    "Error: la nota debe estar entre 0 y 10. Nota recibida: " + e.getNota());
        }

        listaEstudiantes.add(e);
    }

    public void mostrarEstudiantes(ArrayList<Estudiante> listaEstudiantes) {

        for (Estudiante e : listaEstudiantes) {
            System.out.println("Nombre: " + e.getNombre() + ", Apellido: " + e.getApellido() + ", Nota: " + e.getNota());
        }
    }

    public void ordenarPorNota(ArrayList<Estudiante> listaEstudiantes) {
        Collections.sort(listaEstudiantes, new ComparadorEstudiantesPorNota());

    }

}
