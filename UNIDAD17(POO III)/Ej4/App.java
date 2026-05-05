public class App {
    public static void main(String[] args) {

        Producto p1 = new Producto("Ratón", "PR01", 15.0);
        Cliente c1 = new Cliente("Pepe", "prueba");

        int unidades = 3;
        double totalCompra = p1.getPrecio() * unidades;

        

        p1.mostrarInfo();
        c1.mostrarDatos();

        System.out.println("Productos creados: " + Producto.totalProductos);
        System.out.println("Clientes creados: " + Cliente.totalClientes);
        System.out.println("Compras realizadas: " + Compra.totalCompras);
    }
}
