
public class CocheAbstracto extends VehiculoAbstracto {
    private double VelocidadMax;

    public CocheAbstracto(double VelocidadMax, String marca, String modelo) {
        super(marca, modelo);
        this.VelocidadMax = VelocidadMax;
    }

    @Override
    public void conducir() {
        System.out.println("El coche se está conduciendo");
    }

}
