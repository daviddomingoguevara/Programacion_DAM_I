
public class Carrito {
    Producto[] listaProductos;
    int[] cantidades;
    private int contador = 0;

    public Carrito() {
        this.listaProductos = new Producto[10];
        this.cantidades = new int[10];
    }

    public void anadirACarrito(Producto p, int cantidad) {
        if (contador < listaProductos.length) {
            listaProductos[contador] = p;
            cantidades[contador] = cantidad;
            contador++;
            System.out.println("Añadido al carrito: " + p.getNombre() + " x" + cantidad);
        } else {
            System.out.println("El carrito esta lleno.");
        }

    }

    public void eliminarDeCarrito(Producto p) {
        for (int i = 0; i < contador; i++) {
            if (listaProductos[i] != null && listaProductos[i].getNombre().equals(p.getNombre())) {
                listaProductos[i] = null;
                cantidades[i] = 0;
                System.out.println("Eliminado: " + p.getNombre());
            }
        }

    }

    public double consultarTotal() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            if (listaProductos[i] != null) {
                total += listaProductos[i].getPrecio() * cantidades[i];
            }
        }
        return total;
    }

    public void vaciar() {
        this.listaProductos = new Producto[10];
        this.cantidades = new int[10];
        this.contador = 0;
    }

    public Compra confirmarCompra(Cliente cliente) {
        if (contador == 0)
            return null;

        // VALIDACIÓN
        for (int i = 0; i < contador; i++) {
            if (listaProductos[i] == null)
                continue;

            Producto p = listaProductos[i];

            // Validar Stock
            if (!p.tieneStock(cantidades[i])) {
                System.out.println("Error: No hay suficiente stock de " + p.getNombre());
                return null;
            }

            // Validar Estado y Caducidad
            if (!p.esValidoParaVenta()) {
                return null;
            }
        }

        // Restar stock
        for (int i = 0; i < contador; i++) {
            if (listaProductos[i] != null) {
                listaProductos[i].reducirStock(cantidades[i]);
            }
        }

        // Crear el objeto Compra
        
        Compra nuevaCompra = new Compra(cantidades, cliente,contador, Compra.generarNumCompra(), listaProductos, consultarTotal());

        // Vaciar carrito tras éxito
        vaciar();

        return nuevaCompra;
    }

    public Producto[] getListaProductos() {
        return listaProductos;
    }

    public int getContador() {
        return contador;
    }

    @Override
    public String toString() {
        return "Carrito [Items=" + contador + ", Total=" + consultarTotal() + "]";
    }
}
