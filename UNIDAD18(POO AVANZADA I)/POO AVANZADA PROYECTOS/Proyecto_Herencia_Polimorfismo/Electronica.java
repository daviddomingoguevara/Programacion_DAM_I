public class Electronica extends Producto {
    private int garantiaMeses;
    private String marca;
    private double consumo;

    public Electronica(boolean estado, String nombre, double precio, String proveedor, int stock, 
                       int garantia, String marca, double consumo) {
        super(estado, nombre, precio, proveedor, stock);
        this.garantiaMeses = garantia;
        this.marca = marca;
        this.consumo = consumo;
    }
}