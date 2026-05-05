import java.util.Arrays;

public class Biblioteca {
    private Libro[] listaLibros;
    private String nombreBiblio;
    private int contador;

    public Biblioteca(String nombreBiblio, int capacidad){
        listaLibros = new Libro[capacidad];
        this.nombreBiblio=nombreBiblio;
        
    }

    public void registrarLibro(Libro l) {
        
            listaLibros[contador] = l;
            contador++;
        
    }

    @Override
    public String toString() {
        return "Biblioteca [listaLibros=" + Arrays.toString(listaLibros) + ", nombreBiblio=" + nombreBiblio
                + ", contador=" + contador + "]";
    }

}