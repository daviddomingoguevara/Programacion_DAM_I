public abstract class DIndividual implements Deporte {

    protected String nombre;

    public DIndividual(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void registrarGanador(String jugador) {
        System.out.println("Ganador individual: " + jugador);
    }

    public abstract void juegoLimpio();

}