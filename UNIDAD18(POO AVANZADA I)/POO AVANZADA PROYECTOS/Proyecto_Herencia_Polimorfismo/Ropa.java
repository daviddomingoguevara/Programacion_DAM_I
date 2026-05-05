public class Ropa extends Producto {
    private String talla;
    private String color;
    private String material;

    public Ropa(boolean estado, String nombre, double precio, String proveedor, int stock, 
                String talla, String color, String material) {
        super(estado, nombre, precio, proveedor, stock);
        this.talla = talla;
        this.color = color;
        this.material = material;
    }
}
