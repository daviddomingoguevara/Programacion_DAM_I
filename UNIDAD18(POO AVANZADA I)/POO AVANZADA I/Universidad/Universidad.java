import java.util.Arrays;

public class Universidad {
    private String nombre;
    private Estudiante[] estudiantes;
    private int contador;

    public Universidad(String nombre, int capacidad) {
        this.nombre = nombre;
        estudiantes = new Estudiante[capacidad];
        contador = 0;
    }

    public void registrarEstudiante(Estudiante estudiante) {
        if (contador < estudiantes.length) {
            estudiantes[contador] = estudiante;
            contador++;
        } else {
            System.out.println("No caben más estudiantes.");
        }
    }

    @Override
    public String toString() {
        return "Universidad [nombre=" + nombre + ", estudiantes=" + Arrays.toString(estudiantes) + ", contador="
                + contador + "]";
    }

    
}
