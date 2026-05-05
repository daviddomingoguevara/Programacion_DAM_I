public class Libro {
    private String titulo;
    private String autor;
    private int anyopublicacion;

    public Libro(int anyopublicacion, String autor, String titulo) {
        this.anyopublicacion = anyopublicacion;
        this.autor = autor;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnyopublicacion() {
        return anyopublicacion;
    }

    public void setAnyopublicacion(int anyopublicacion) {
        this.anyopublicacion = anyopublicacion;
    }

    @Override
    public String toString() {
        return "Libro [titulo=" + titulo + ", autor=" + autor + ", anyopublicacion=" + anyopublicacion + "]";
    }


    
}
