import java.util.Scanner;

public class AppAgenda {

    public static void main(String[] args) {
        AgendaContactos agenda = new AgendaContactos();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- AGENDA DE CONTACTOS ---");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar teléfono");
            System.out.println("4. Modificar teléfono");
            System.out.println("5. Eliminar contacto");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();
                    agenda.añadirContacto(nombre, telefono); 
                    System.out.println("Contacto añadido.");
                    break;

                case 2:
                    agenda.mostrarContactos();
                    break;

                case 3:
                    System.out.print("Nombre a buscar: ");
                    nombre = sc.nextLine();
                    String tel = agenda.buscarTelefono(nombre);
                    if (tel != null) {
                        System.out.println("Teléfono: " + tel);
                    } else {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Nombre a modificar: ");
                    nombre = sc.nextLine();
                    System.out.print("Nuevo teléfono: ");
                    telefono = sc.nextLine();
                    if (agenda.modificarTelefono(nombre, telefono)) {
                        System.out.println("Teléfono actualizado.");
                    } else {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Nombre a eliminar: ");
                    nombre = sc.nextLine();
                    if (agenda.eliminarContacto(nombre)) {
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 6); // ✅ corregido

        sc.close();
    }
}   