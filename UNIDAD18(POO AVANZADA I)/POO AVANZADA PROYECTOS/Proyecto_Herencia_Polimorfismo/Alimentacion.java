import java.time.LocalDate;

public class Alimentacion extends Producto {
    private LocalDate fechaCaducidad;
    private double peso;
    private boolean esPerecedero;

    public Alimentacion(boolean estado, String nombre, double precio, String proveedor, int stock, 
                        LocalDate caducidad, double peso, boolean perecedero) {
        super(estado, nombre, precio, proveedor, stock);
        this.fechaCaducidad = caducidad;
        this.peso = peso;
        this.esPerecedero = perecedero;
    }

    @Override
    public boolean esVendible() {
        // Si caducó, devuelve false (sin error)
        if (LocalDate.now().isAfter(fechaCaducidad)) {
            return false;
        }
        return super.esVendible();
    }
}