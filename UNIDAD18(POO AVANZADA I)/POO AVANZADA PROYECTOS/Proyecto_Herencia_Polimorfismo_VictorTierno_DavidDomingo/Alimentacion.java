import java.time.LocalDateTime;

public class Alimentacion extends Producto {
    private LocalDateTime fechaCaducidad;
    private double peso;
    private boolean esPerecedero;

    //constructor
    public Alimentacion(String nombre, double precio, int stock, boolean estado, String proveedor,
            LocalDateTime fechaCaducidad, double peso, boolean esPerecedero) {
        super(nombre, precio, stock, estado, proveedor);
        this.fechaCaducidad = fechaCaducidad;
        this.peso = peso;
        this.esPerecedero = esPerecedero;
    }

    //si la fecha actual es posterior a la de caducidad, devuelve falso
    public boolean estaCaducado() {
        return LocalDateTime.now().isAfter(fechaCaducidad);
    }

    @Override
    public boolean esValidoParaVenta() {

        if (!isEstado()) {
            System.out.println("Producto inactivo.");
            return false;
        }

        if (getStock() <= 0) {
            System.out.println("Sin stock.");
            return false;
        }

        if (estaCaducado()) {
            System.out.println("Error: " + getNombre() + " está caducado.");
            return false;
        }

        return true;
    }

}