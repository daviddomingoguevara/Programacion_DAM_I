import java.util.ArrayList;
import java.util.Collections;

public class AppEstudiante {

    public static void main(String[] args) {

        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        GestionEstudiantes g = new GestionEstudiantes();

        try {
            g.agregarEstudiante(estudiantes, new Estudiante("David", "Gomez", 8.5));
            g.agregarEstudiante(estudiantes, new Estudiante("Ana", "Lopez", 9.2));
            g.agregarEstudiante(estudiantes, new Estudiante("Carlos", "Gomez", 11.8));
            g.agregarEstudiante(estudiantes, new Estudiante("Pepe", "Rodriguez", 5.5));
            g.agregarEstudiante(estudiantes, new Estudiante("Juan", "García", 12.5));
        } catch (NotaInvalidaException e) {
            System.out.println(e.getMessage());
        }

        Collections.sort(estudiantes);
        System.out.println("Ordenados por apellido:");
        g.mostrarEstudiantes(estudiantes);

        try {
            g.agregarEstudiante(estudiantes, new Estudiante("Jorge", "Sánchez", 12));
        } catch (NotaInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        g.ordenarPorNota(estudiantes);
        System.out.println("Ordenados por nota:");
        g.mostrarEstudiantes(estudiantes);
    }
}
