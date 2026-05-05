public class Electronica extends Producto {
    private int mesesGarantia;
    private String marca;
    private double consumo;

    public Electronica(String nombre, double precio, int stock, boolean estado, String proveedor, int mesesGarantia,
            String marca, double consumo) {
        super(nombre, precio, stock, estado, proveedor);
        this.mesesGarantia = mesesGarantia;
        this.marca = marca;
        this.consumo = consumo;
    }
}

