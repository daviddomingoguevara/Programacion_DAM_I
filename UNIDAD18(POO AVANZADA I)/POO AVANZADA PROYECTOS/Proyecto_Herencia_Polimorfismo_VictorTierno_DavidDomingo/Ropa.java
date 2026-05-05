public class Ropa extends Producto {
    private String talla;
    private String color;
    private String material;

    public Ropa(String nombre, double precio, int stock, boolean estado, String proveedor, String talla, String color,
            String material) {
        super(nombre, precio, stock, estado, proveedor);
        this.talla = talla;
        this.color = color;
        this.material = material;
    }

    

}