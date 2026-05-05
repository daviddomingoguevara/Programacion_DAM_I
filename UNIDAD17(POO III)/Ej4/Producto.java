public class Producto {

    public String nombre;
    String codigo;  
    private double precio;

    // Atributo static
    public static int totalProductos = 0;

    public Producto(String nombre, String codigo, double precio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
        totalProductos++;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void mostrarInfo() {
        System.out.println("Producto: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Precio: " + precio + " €");
    }
}
