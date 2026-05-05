import java.util.Arrays;

public class Coche {
    private Rueda[] ruedas;
    private String nombreCoche;
    private int cantidadRuedas;
    

    public Coche(int numeroRuedas) {
        ruedas = new Rueda[numeroRuedas];
        cantidadRuedas=0;//ruedas creadas
    }

    public void addRueda(String marca, int tamanio){
        ruedas[cantidadRuedas]= new Rueda(marca, tamanio);
        cantidadRuedas++;
    }

    @Override
    public String toString() {
        return "Coche [ruedas=" + Arrays.toString(ruedas) + ", nombreCoche=" + nombreCoche + ", cantidadRuedas="
                + cantidadRuedas + "]";
    }
    
}
