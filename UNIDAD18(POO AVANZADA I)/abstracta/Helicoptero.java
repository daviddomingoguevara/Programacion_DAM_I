
public class Helicoptero extends VehiculoAereo {
    private String tipo;

    public Helicoptero(String tipo, double alturaMax, String marca, String modelo) {
        super(alturaMax, marca, modelo);
        this.tipo = tipo;
    }

    @Override
    public void despegar(){
        System.out.println("El helicoptero esta despegando");
    }

    @Override
    public void aterrizar(){
        System.out.println("El helicoptero esta aterrizando");
    }
    
}
