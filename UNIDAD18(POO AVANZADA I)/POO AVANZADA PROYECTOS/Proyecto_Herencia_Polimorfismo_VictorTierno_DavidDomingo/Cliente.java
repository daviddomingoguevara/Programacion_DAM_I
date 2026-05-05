public class Cliente extends Usuario {

    private Carrito carrito;  
    private Compra [] historialCompras;
    private int contadorCompras;
    

    public Cliente(String nombre, String email, String contrasena) {
        super(nombre, email, contrasena);
        this.carrito=new Carrito();
        this.historialCompras= new Compra[50];
        this.contadorCompras=0;
    }

    public void anadirProductos(Producto p, int cantidad){
        if (p != null && p.esValidoParaVenta() && p.tieneStock(cantidad) && cantidad > 0) {
            carrito.anadirACarrito(p, cantidad);
        } else {
            System.out.println("No se puede añadir: Producto inválido o sin stock.");
        }
    }

    public void eliminarProducto(Producto p) {
        carrito.eliminarDeCarrito(p);
    }

    public void vaciarCarrito(){
        carrito.vaciar();
    }

    public double  consultarTotalCarrito(){
        return carrito.consultarTotal();
    }

    public void realizarCompra() {
        
        Compra c = carrito.confirmarCompra(this);
        
        if(c != null){
            // Si devuelve una compra, la guardamos en el historial
            if (contadorCompras < historialCompras.length) {
                historialCompras[contadorCompras] = c;
                contadorCompras++;
                System.out.println("¡Compra realizada con éxito!");
            }
        } else {
            System.out.println("No se pudo completar la compra.");
        }
    }

    public void verHistorial() {
        System.out.println("--- Historial de Compras de " + getNombre() + " ---");
        for(int i=0; i<contadorCompras; i++) {
            System.out.println(historialCompras[i]);
        }
    }

   


    
}