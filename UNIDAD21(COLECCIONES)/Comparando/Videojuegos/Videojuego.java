
public class Videojuego implements Comparable<Videojuego> {

    private String titulo;
    private int puntuacion;// 0 a 100
    int anyo;

    public Videojuego(int anyo, int puntuacion, String titulo) {
        this.anyo = anyo;
        this.puntuacion = puntuacion;
        this.titulo = titulo;
    }

    //Orden descendente por puntuación
    @Override
    public int compareTo(Videojuego otro) {

        return Integer.compare(otro.puntuacion, this.puntuacion);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public int getAnyo() {
        return anyo;
    }

    public void setAnyo(int anyo) {
        this.anyo = anyo;
    }

    @Override
    public String toString() {
        return "Videojuego [titulo=" + titulo + ", puntuacion=" + puntuacion + ", anyo=" + anyo + "]";
    }

}
