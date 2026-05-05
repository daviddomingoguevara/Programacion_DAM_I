public class Vuelo {

    private String codigo;
    private String origen;
    private String destino;
    private int capacidad;
    private int asientosDisponibles;

    public Vuelo(String codigo, String origen, String destino, int capacidad) {
        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
        this.capacidad = capacidad;
        this.asientosDisponibles = capacidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getAsientosDisponibles() {
        return asientosDisponibles;
    }

    // Actualiza los asientos disponibles
    public boolean reservarAsientos(int cantidad) {
        if (asientosDisponibles >= cantidad) {
            asientosDisponibles -= cantidad;
            return true;
        } else {
            System.out.println("No hay suficientes asientos disponibles.");
            return false;
        }
    }

    public void mostrarInfo() {
        System.out.println("Código: " + codigo);
        System.out.println("Origen: " + origen);
        System.out.println("Destino: " + destino);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Asientos disponibles: " + asientosDisponibles);
    }
}
