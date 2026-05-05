public class Plato {

    private String descripcion;
    private static double precio;

    public static int totalPlatos = 0;

    public Plato(String descripcion, double precio) {
        this.descripcion = descripcion;
        this.precio = precio;
        totalPlatos++;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void mostrarDatos() {
        System.out.println("Plato: " + descripcion);
        System.out.println("Precio: " + precio + " €");
    }
}
