public class SuscripcionPremium extends Suscripcion {

    public SuscripcionPremium(String id, String nombre, int numMeses) {
        super(id, nombre, numMeses);
    }

    @Override
    public double calcularPrecioMensual() {
        double precio = 14.99;

        if (numMeses < 6) {
            precio += 5;
        }

        return precio;
    }

    @Override
    public String getDescripcion() {
        return "Plan Premium";
    }
}
