
public class Empleado extends Usuario { 

    public Empleado(String contrasena, String email, String nombre) {
        super(contrasena, email, nombre);
    }

    public void crearProductos() {
    }

    public void modificarProductos() {
    }

    public boolean disponibilidadProductos() {
        return true;
    }// se activan o desactivan los productos
}
