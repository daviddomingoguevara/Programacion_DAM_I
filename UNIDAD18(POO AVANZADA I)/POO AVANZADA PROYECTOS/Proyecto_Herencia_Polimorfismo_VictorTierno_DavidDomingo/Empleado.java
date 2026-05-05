import java.time.LocalDateTime;

public class Empleado extends Usuario {

    private static Producto producto;
    private  int contadorProductos;

    public Empleado(String nombre, String email, String contrasena) {
        super(nombre, email, contrasena);
        
        contadorProductos=0;
        

    }

    public Producto crearProductoRopa(String nombre, double precio, int stock, boolean estado, String proveedor, String talla, String color, String material) {
        producto = new Ropa(nombre, precio, stock, estado, proveedor, talla, color, material);
        contadorProductos++;
        return producto;
    }

    public Producto crearProductoElectronica(String nombre, double precio, int stock, boolean estado, String proveedor, int mesesGarantia, String marca, double consumo) {
        producto = new Electronica(nombre, precio, stock, estado, proveedor, mesesGarantia, marca, consumo);
        contadorProductos++;
        return producto;        
    }

    public Producto crearProductoAlimentacion(String nombre, double precio, int stock, boolean estado, String proveedor, LocalDateTime fechaCaducidad, double peso, boolean esPerecedero) {
        producto = new Alimentacion(nombre, precio, stock, estado, proveedor,  fechaCaducidad,  peso,  esPerecedero);
        contadorProductos++; 
        return producto;       
    }

    public void modificarProducto(Producto p, double nuevoPrecio, int nuevoStock) {
        if(p != null) {
            p.setPrecio(nuevoPrecio);
            p.setStock(nuevoStock);
            System.out.println("Producto modificado: " + p.getNombre());
        }
    }
    

    public void cambiarEstadoProducto(Producto producto ){
        if(producto.isEstado()){
            producto.setEstado(false);
            System.out.println("Este producto no esta disponible");
        }else{
            producto.setEstado(true);
            System.out.println("Este producto está disponible");
        }
    }

    public void modificarProducto(Producto producto) {

        System.out.println("Nuevo precio: ");
        double precio = 15.50;

        System.out.println("Nuevo stock: ");
        int stock = 20;


        producto.setPrecio(precio);
        producto.setStock(stock);

        System.out.println("Producto modificado correctamente.");
    }


    

}