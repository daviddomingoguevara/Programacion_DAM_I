
import java.util.ArrayList;
import java.util.Scanner;

public class AgendaContactos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> contactos = new ArrayList<>();
        ArrayList<String> telefonos = new ArrayList<>();

        int opcion;
        do {
            System.out.println("AGENDA DE CONTACTOS TELEFÓNICOS");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Ver contacto");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    //pide los datos de nombre y telefóno para insertarlos en cada lista
                    System.out.println("Nombre: ");
                    String nombre = sc.next();
                    System.out.println("Teléfono");
                    String tlf = sc.nextLine();

                    //añade a cada una de lal listas los valores
                    contactos.add(nombre);
                    telefonos.add(tlf);
                    System.out.println("Contacto guardado");
                    break;
                default:
                    System.out.println("opción no válida");
            }

        } while (opcion != 4);
    }

}
