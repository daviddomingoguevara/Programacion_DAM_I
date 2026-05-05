
import java.util.ArrayList;
import java.util.Scanner;

public class AgendaContactos {

    static ArrayList<Contacto> agenda = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    añadirContacto();
                    break;
                case 2:
                    mostrarContactos();
                    break;
                case 3:
                    buscarContacto();
                    break;
                case 4:
                    eliminarContacto();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 5);
    }

    public static void mostrarMenu() {
        System.out.println("--- AGENDA ---");
        System.out.println("1. Añadir contacto");
        System.out.println("2. Mostrar contactos");
        System.out.println("3. Buscar contacto");
        System.out.println("4. Eliminar contacto");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    public static void añadirContacto() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido1: ");
        String ap1 = sc.nextLine();

        System.out.print("Apellido2: ");
        String ap2 = sc.nextLine();

        String[] telefonos = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Teléfono " + (i + 1) + " (enter para omitir): ");
            String tel = sc.nextLine();
            if (!tel.isEmpty()) {
                telefonos[i] = tel;
            }
        }

        Contacto c = new Contacto(nombre, ap1, ap2, telefonos);
        agenda.add(c);

        System.out.println("Contacto añadido.");
    }

    public static void mostrarContactos() {
        if (agenda.isEmpty()) {
            System.out.println("No hay contactos.");
        } else {
            for (Contacto c : agenda) {
                System.out.println(c);
            }
        }
    }

    public static void buscarContacto() {
        System.out.print("Introduce nombre a buscar: ");
        String nombre = sc.nextLine();

        for (Contacto c : agenda) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println(c);
                return;
            }
        }

        System.out.println("Contacto no encontrado.");
    }

    public static void eliminarContacto() {
        System.out.print("Nombre del contacto a eliminar: ");
        String nombre = sc.nextLine();

        for (Contacto c : agenda) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                agenda.remove(c);
                System.out.println("Contacto eliminado.");
                return;
            }
        }

        System.out.println("No se encontró el contacto.");
    }
}
