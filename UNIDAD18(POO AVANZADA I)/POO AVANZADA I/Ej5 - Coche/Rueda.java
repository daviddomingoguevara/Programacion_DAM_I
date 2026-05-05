

public class Rueda {
    private String marca;
    private int tamanio;

    public Rueda(String marca, int tamanio) {
        this.marca = marca;
        this.tamanio = tamanio;
    }

    public String getMarca() {
        return marca;
    }

    public int getTamanio() {
        return tamanio;
    }

    @Override
    public String toString() {
        return "Rueda [marca=" + marca + ", tamanio=" + tamanio + "]";
    }

    
    
     
   

}
