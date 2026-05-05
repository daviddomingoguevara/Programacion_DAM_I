
import java.time.LocalDate;

public class Compra {
    private static int contadorCompra = 1;

    private int numeroCompra;
    private Cliente cliente;
    private Producto[] productos;
    private int[] cantidades;
    private int numProductos;
    private double total;
    private LocalDate fechaConfirmacion;

    public Compra(int[] cantidades, Cliente cliente, int numProductos, int numeroCompra, Producto[] productos, double total) {
        this.cantidades = cantidades; 
        this.cliente = cliente;
        this.fechaConfirmacion = LocalDate.now();
        this.numProductos = numProductos;
        this.numeroCompra = numeroCompra;
        this.productos = productos; 
        this.total = total;
    }

    public static int generarNumCompra() {
        return contadorCompra++;
    }
    
    @Override
    public String toString() {
        return "Compra Nº" + numeroCompra + " | Total: " + total + "EUR | Fecha: " + fechaConfirmacion;
    }

}