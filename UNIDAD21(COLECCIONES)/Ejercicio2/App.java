public class App {
    public static void main(String[] args) {
        ToDoList lista = new ToDoList();

        lista.añadirTarea("Estudiar Java");
        lista.añadirTarea("Hacer ejercicio");

        lista.verTareas();

        lista.eliminarTarea(0);

        lista.verTareas();
    }
    
}
