import java.util.ArrayList;

public class ToDoList {
    private ArrayList<String> tareas;

    // Constructor
    public ToDoList() {
        tareas = new ArrayList<>();
    }

    // Añadir tarea
    public void añadirTarea(String tarea) {
        tareas.add(tarea);
        System.out.println("Tarea añadida: " + tarea);
    }

    // Ver todas las tareas
    public void verTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas en la lista.");
        } else {
            System.out.println("Lista de tareas:");
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println((i + 1) + ". " + tareas.get(i));
            }
        }
    }


    public void eliminarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            System.out.println("Tarea eliminada: " + tareas.get(indice));
            tareas.remove(indice);
        } else {
            System.out.println("Índice no válido.");
        }
    }
}
