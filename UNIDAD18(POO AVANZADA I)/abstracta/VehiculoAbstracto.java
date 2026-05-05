
public abstract class VehiculoAbstracto {
    protected String marca;
    protected String modelo;

    public VehiculoAbstracto(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    

    public abstract void conducir();   
    
}
