
import java.time.LocalDateTime;


public class App {
    public static void main(String[] args) {

        Cliente c1 = new Cliente("Pepe", "pepe@gmail.com", "1234");
        Empleado e2 = new Empleado("Pablo", "pablo@gmail.com", "1111");

        // Creamos array de productos
        Producto[] productos = new Producto[5];

        System.out.println("--- EMPLEADO CREANDO STOCK ---");
        productos[0] = e2.crearProductoRopa("Camiseta", 12, 10, true, "Adidas", "S", "amarillo", "Algodón");
        productos[1] = e2.crearProductoElectronica("Iphone 15", 850, 3, true, "Apple", 3, "Iphone", 100);
        
        
        productos[2] = e2.crearProductoAlimentacion("Filete de Ternera", 14.50, 10, true, "Ahorramas", LocalDateTime.now().plusDays(5), 1.10, false);

        // Modificaciones
        e2.cambiarEstadoProducto(productos[2]);
        e2.cambiarEstadoProducto(productos[2]);
        e2.modificarProducto(productos[0], 15.00, 20);

        // Interacción Cliente
        System.out.println("\n--- CLIENTE COMPRANDO ---");
        c1.anadirProductos(productos[1], 2);//añade productos al carrito (y su cantidad)
        c1.anadirProductos(productos[2], 3);

        System.out.println("Total Carrito: " + c1.consultarTotalCarrito() + "EUR");

        // Finalizar Compra
        c1.realizarCompra();

        // Ver resultados
        c1.verHistorial();
        

        
    }
    
}
