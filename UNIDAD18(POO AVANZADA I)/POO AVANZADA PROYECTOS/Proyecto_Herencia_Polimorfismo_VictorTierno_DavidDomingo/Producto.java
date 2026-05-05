public abstract class Producto {
    protected static int identificador = 1;

    public static void setIdentificador(int identificador) {
        Producto.identificador = identificador;
    }

    protected String nombre;
    protected double precio;
    protected int stock;
    protected boolean estado;
    protected String proveedor;

    public Producto(String nombre, double precio, int stock, boolean estado, String proveedor) {
        this.identificador=generarIdentificador();
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.estado = estado;
        this.proveedor = proveedor;
    }

    public static int generarIdentificador(){
        return identificador++;
    }

    public boolean esValidoParaVenta() {
        if (!estado) {
            System.out.println("Error: " + nombre + " está desactivado.");
            return false;
        }
        return true; 
    }

    

    public boolean tieneStock(int cantidad) {
        return this.stock >= cantidad;
    }

    public void reducirStock(int cantidad) {
        if (tieneStock(cantidad)) {
            this.stock -= cantidad;
        }
    }

    public static int getIdentificador() {
        return identificador;
    }

    

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public boolean isEstado() {
        return estado;
    }

    public String getProveedor() {
        return proveedor;
    }

    @Override
    public String toString() {
        return "Producto [nombre=" + nombre + ", precio=" + precio + ", stock=" + stock + ", estado=" + estado
                + ", proveedor=" + proveedor + "]";
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

}
