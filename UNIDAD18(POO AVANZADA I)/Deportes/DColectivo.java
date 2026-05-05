public abstract class DColectivo implements Deporte {

    protected String nombre;
    protected Arbitro arbitro;

    public DColectivo(String nombre, Arbitro arbitro) {
        this.nombre = nombre;
        this.arbitro = arbitro;
    }

    public String getNombre() {
        return nombre;
    }

    public void registrarGanador(String equipo) {
        System.out.println("Equipo ganador: " + equipo);
    }

    @Override
    public String toString() {
        return "Deporte Colectivo: " + nombre;
    }
}