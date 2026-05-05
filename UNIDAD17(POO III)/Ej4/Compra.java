public class Compra {

    private String codigoProducto;
    private String idCliente;
    private int unidades;
    private double total;

    // static para contar compras
    public static int totalCompras = 0;

    public Compra(String codigoProducto, String idCliente, int unidades, double total) {
        this.codigoProducto = codigoProducto;
        this.idCliente = idCliente;
        this.unidades = unidades;
        this.total = total;
        totalCompras++;
    }

    public void mostrarDetalle() {
        System.out.println("Detalle de la compra:");
        System.out.println("Producto: " + codigoProducto);
        System.out.println("Cliente: " + idCliente);
        System.out.println("Unidades: " + unidades);
        System.out.println("Total: " + total + " €");
    }
}
