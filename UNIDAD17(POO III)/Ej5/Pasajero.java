public class Pasajero {

    private String nombre;
    private String identificador;

    public Pasajero(String nombre, String identificador) {
        this.nombre = nombre;
        this.identificador = identificador;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + identificador);
    }
}
