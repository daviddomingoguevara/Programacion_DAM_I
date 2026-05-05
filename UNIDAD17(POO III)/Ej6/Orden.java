public class Orden {

    private int numeroMesa;
    private String idCliente;
    private String descripcionPlato;
    private int numeroComensales;
    private double total;

    public static int totalOrdenes = 0;

    public Orden(int numeroMesa, String idCliente, String descripcionPlato, int numeroComensales, double total) {

        this.numeroMesa = numeroMesa;
        this.idCliente = idCliente;
        this.descripcionPlato = descripcionPlato;
        this.numeroComensales = numeroComensales;
        this.total = total;
        totalOrdenes++;
    }

    public void mostrarDetalle() {
        System.out.println("Detalle de la orden:");
        System.out.println("Mesa: " + numeroMesa);
        System.out.println("Cliente: " + idCliente);
        System.out.println("Plato: " + descripcionPlato);
        System.out.println("Comensales: " + numeroComensales);
        System.out.println("Total: " + total + " €");
    }

    public double costeOrden(){
        total = numeroComensales*getPrecio;
    }
}
