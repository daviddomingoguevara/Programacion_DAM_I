
public abstract class VehiculoAereo extends VehiculoAbstracto {

    private double alturaMax;

    public VehiculoAereo(double alturaMax, String marca, String modelo) {
        super(marca, modelo);
        this.alturaMax = alturaMax;
    }


    

    @Override
    public  void conducir(){
        System.out.println("El vehículo aéreo se está conduciendo");
    }

    public abstract void despegar();
    public abstract void aterrizar();

    
}
