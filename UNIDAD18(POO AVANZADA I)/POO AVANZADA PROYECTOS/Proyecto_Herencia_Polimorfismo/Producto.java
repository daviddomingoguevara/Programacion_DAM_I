
public abstract class Producto {
    // Atributos
    protected int identificador;
    protected String nombre;
    protected double precio;
    protected int stock;
    protected boolean estado;
    protected String proveedor;


    private static int contadorId = 1;

    
    public Producto(boolean estado, String nombre, double precio, String proveedor, int stock) {
        this.identificador = contadorId;
        contadorId++; 
        this.estado = estado;
        this.nombre = nombre;
        this.precio = precio;
        this.proveedor = proveedor;
        this.stock = stock;
    }


    public boolean esVendible() {
        if (estado == true && stock > 0) {
            return true;
        } else {
            return false;
        }
    }

    // Devuelve true si se pudo restar, false si no habia stock
    public boolean reducirStock(int cantidad) {
        if (cantidad > stock) {
            return false; // Fallo
        } else {
            this.stock = this.stock - cantidad;
            return true; // Éxito
        }
    }

    // Getters
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getIdentificador() { return identificador; }
    public int getStock() { return stock; }
    
    // Setters para el empleado
    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock) { this.stock = stock; }
    public void setEstado(boolean estado) { this.estado = estado; }

    // Necesario para comparar productos en el array
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        Producto otro = (Producto) obj;
        return this.identificador == otro.identificador;
    }
    
    @Override
    public String toString() {
        return nombre + " (" + precio + "€)";
    }
}