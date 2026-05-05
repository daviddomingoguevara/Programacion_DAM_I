import java.util.Arrays;

public class Contacto {
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String[] telefonos;

    public Contacto(String nombre, String apellido1, String apellido2, String[] telefonos) {
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.telefonos = new String[5];

        for (int i = 0; i < telefonos.length && i < 5; i++) {
            this.telefonos[i] = telefonos[i];
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public String[] getTelefonos() {
        return telefonos;
    }

    public void setTelefono(int posicion, String telefono) {
        if (posicion >= 0 && posicion < 5) {
            telefonos[posicion] = telefono;
        }
    }

    @Override
    public String toString() {
        return nombre + " " + apellido1 + " " + apellido2 +
                " - Teléfonos: " + Arrays.toString(telefonos);
    }
}