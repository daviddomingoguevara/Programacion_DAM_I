
public class Moto extends Vehiculo{

    private int cilindrada;

    public Moto(int cilindrada, String marca, String modelo) {
        super(marca, modelo);
        this.cilindrada = cilindrada;
    }

    @Override
    public void acelerar() {
        System.out.println("La moto acelera ágilmente");
    }

    @Override
    public String toString() {
        return "Moto [cilindrada=" + cilindrada + ", toString()=" + super.toString() + "]";
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    

    
    
}
