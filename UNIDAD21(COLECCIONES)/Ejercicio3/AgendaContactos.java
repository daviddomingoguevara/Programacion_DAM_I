import java.util.ArrayList;

public class AgendaContactos {

    private ArrayList<String[]> agenda;

    public AgendaContactos() {
        agenda = new ArrayList<>();
    }

    public void añadirContacto(String nombre, String telefono) {
        String[] contacto = new String[2];
        contacto[0] = nombre;
        contacto[1] = telefono;
        agenda.add(contacto);
    }

    public void mostrarContactos() {
        if (agenda.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        for (String[] contacto : agenda) {
            System.out.println("Nombre: " + contacto[0] + " - Teléfono: " + contacto[1]);
        }
    }

    public String buscarTelefono(String nombre) {
        for (String[] contacto : agenda) {
            if (contacto[0].equalsIgnoreCase(nombre)) {
                return contacto[1];
            }
        }
        return null;
    }

    public boolean eliminarContacto(String nombre) {
        for (int i = 0; i < agenda.size(); i++) {
            if (agenda.get(i)[0].equalsIgnoreCase(nombre)) {
                agenda.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean modificarTelefono(String nombre, String nuevoTelefono) {
        for (String[] contacto : agenda) {
            if (contacto[0].equalsIgnoreCase(nombre)) {
                contacto[1] = nuevoTelefono;
                return true;
            }
        }
        return false;
    }
}