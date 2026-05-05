
public class Coche extends Vehiculo {
    

    private int numpPuertas;

    public Coche(int numpPuertas, String marca, String modelo) {
        super(marca, modelo);
        this.numpPuertas = numpPuertas;
    }

    @Override
    public void acelerar() {
        System.out.println("El coche acelera rápidamente.");
    }

    public int getNumpPuertas() {
        return numpPuertas;
    }

    public void setNumpPuertas(int numpPuertas) {
        this.numpPuertas = numpPuertas;
    }


    @Override
    public String toString() {
        
        return "Coche [numpPuertas=" + numpPuertas + "]";
    }
    

    



}
