public class Cliente extends Usuario {
    // Capacidad máxima del carrito: 50 productos distintos
    private Producto[] productosCarrito;
    private int[] cantidadesCarrito;

    // Contador para saber cuántos productos hemos metido
    private int contadorItems;

    private Compra[] historialCompras;
    private int contadorHistorial;

    public Cliente(String nombre, String email, String password) {
        super(nombre, email, password);
        this.productosCarrito = new Producto[50];
        this.cantidadesCarrito = new int[50];
        this.contadorItems = 0;

        this.historialCompras = new Compra[100];
        this.contadorHistorial = 0;
    }

    public void agregarAlCarrito(Producto p, int cantidad) {
        if (!p.esVendible()) {
            System.out.println("Producto no disponible.");
            return;
        }
        if (cantidad <= 0)
            return;

        // Buscar si ya existe en el array
        int indiceEncontrado = -1;
        for (int i = 0; i < contadorItems; i++) {
            if (productosCarrito[i].equals(p)) {
                indiceEncontrado = i;
                break;
            }
        }

        if (indiceEncontrado != -1) {
            cantidadesCarrito[indiceEncontrado] += cantidad;
            System.out.println("Actualizado: " + p.getNombre());
        } else {
            if (contadorItems >= productosCarrito.length) {
                System.out.println("ERROR: Carrito lleno.");
                return;
            }
            productosCarrito[contadorItems] = p;
            cantidadesCarrito[contadorItems] = cantidad;
            contadorItems++; // Avanzamos el contador
            System.out.println("Añadido: " + p.getNombre());
        }
    }

    public void vaciarCarrito() {
        // Truco de arrays: solo reiniciamos el contador.
        // Los datos viejos se sobrescribirán la próxima vez.
        contadorItems = 0;
        // Opcional: limpiar referencias para ayudar al recolector de basura
        for (int i = 0; i < productosCarrito.length; i++)
            productosCarrito[i] = null;
    }

    // Getters especiales para arrays
    public Producto[] getProductosCarrito() {
        return productosCarrito;
    }

    public int[] getCantidadesCarrito() {
        return cantidadesCarrito;
    }

    public int getContadorItems() {
        return contadorItems;
    }

    public void realizarCompra() {
        new Compra(this);
    }

    protected void agregarAHistorial(Compra c) {
        if (contadorHistorial < historialCompras.length) {
            historialCompras[contadorHistorial] = c;
            contadorHistorial++;
        } else {
            System.out.println("Historial lleno (borra compras viejas).");
        }
    }
}
