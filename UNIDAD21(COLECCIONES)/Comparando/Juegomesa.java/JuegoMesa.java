public class JuegoMesa implements Comparable<JuegoMesa>{
    private String nombre;
    private int duracionMinutos;
    private int numJugadores;
    
    public JuegoMesa(String nombre, int duracionMinutos, int numJugadores) {
        this.nombre = nombre;
        this.duracionMinutos = duracionMinutos;
        this.numJugadores = numJugadores;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public int getNumJugadores() {
        return numJugadores;
    }

    public void setNumJugadores(int numJugadores) {
        this.numJugadores = numJugadores;
    }

    @Override
    public String toString() {
        return "JuegoMesa [nombre=" + nombre + ", duracionMinutos=" + duracionMinutos + ", numJugadores=" + numJugadores
                + "]";
    }

    @Override
    public int compareTo(JuegoMesa o) {
        // TODO Auto-generated method stub
        return Integer.compare(this.duracionMinutos, o.getDuracionMinutos());
    }


}
