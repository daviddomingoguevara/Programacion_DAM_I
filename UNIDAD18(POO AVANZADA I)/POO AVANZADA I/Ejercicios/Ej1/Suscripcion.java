public abstract class Suscripcion {

    protected String id;
    protected String nombre;
    protected int numMeses;

    public Suscripcion(String id, String nombre, int numMeses) {
        this.id = id;
        this.nombre = nombre;
        this.numMeses = numMeses;
    }

    public abstract double calcularPrecioMensual();

    public abstract String getDescripcion();

    public void mostrarInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Numero de meses: " + numMeses);
        System.out.println("Descripcion: " + getDescripcion());
        System.out.println("Precio mensual: " + calcularPrecioMensual());
    }
}
