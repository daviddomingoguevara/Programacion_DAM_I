import java.time.LocalDate;

public class Compra {
    private static int contadorCompras = 1;

    private int numCompra;
    private Cliente cliente;
    
    // Arrays para guardar lo que se compró (Copia)
    private Producto[] productosComprados;
    private int[] cantidadesCompradas;
    private int itemsComprados; // Cuántos elementos reales hay
    
    private double total;
    private LocalDate fecha;
    private boolean valida;

    public Compra(Cliente cliente) {
        this.valida = false;
        
        // Obtenemos los arrays y el contador real
        Producto[] prodsCliente = cliente.getProductosCarrito();
        int[] cantsCliente = cliente.getCantidadesCarrito();
        int numItems = cliente.getContadorItems();

        if (numItems == 0) {
            System.out.println("ERROR: Carrito vacío.");
            return;
        }

        double tempTotal = 0;

        // 1. VALIDACIÓN (Iteramos solo hasta numItems)
        for (int i = 0; i < numItems; i++) {
            Producto p = prodsCliente[i];
            int cantidad = cantsCliente[i];

            if (!p.esVendible()) {
                System.out.println("ERROR: " + p.getNombre() + " no vendible.");
                return;
            }
            if (p.getStock() < cantidad) {
                System.out.println("ERROR: Stock insuficiente " + p.getNombre());
                return;
            }
            tempTotal += p.getPrecio() * cantidad;
        }

        // 2. EJECUCIÓN
        // Inicializamos arrays de copia con el tamaño exacto necesario
        this.productosComprados = new Producto[numItems];
        this.cantidadesCompradas = new int[numItems];
        this.itemsComprados = numItems;

        // Copiamos datos y reducimos stock
        for (int i = 0; i < numItems; i++) {
            this.productosComprados[i] = prodsCliente[i];
            this.cantidadesCompradas[i] = cantsCliente[i];
            
            // Reducir stock
            productosComprados[i].reducirStock(cantidadesCompradas[i]);
        }

        // 3. FINALIZACIÓN
        this.numCompra = contadorCompras++;
        this.cliente = cliente;
        this.total = tempTotal;
        this.fecha = LocalDate.now();
        this.valida = true;

        cliente.agregarAHistorial(this);
        cliente.vaciarCarrito();
        
        System.out.println("Compra ÉXITO. Ticket #" + this.numCompra);
    }
    
    @Override
    public String toString() {
        if(!valida) return "Compra Errónea";
        return "Compra #" + numCompra + " | Total: " + total + "€";
    }
}