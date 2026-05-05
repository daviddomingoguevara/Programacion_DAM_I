import java.util.Arrays;

public class Ordenador {
    private Componente [] componentes;
    
    private int contador;

    public Ordenador (int numComponentes){
        componentes = new Componente[numComponentes];
        contador = 0;
    }

    public void addComponente(String nombre, String marca, int capacidad){
        componentes[contador] = new Componente(nombre, marca, capacidad);
        contador++;

    }

    @Override
    public String toString() {
        return "Ordenador [componentes=" + Arrays.toString(componentes) +  ", contador=" + contador + "]";
    }


    
}
