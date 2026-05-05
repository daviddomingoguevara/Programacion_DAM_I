public class SuscripcionBasica extends Suscripcion {

    public SuscripcionBasica(String id, String nombre, int numMeses) {
        super(id, nombre, numMeses);
    }

    @Override
    public double calcularPrecioMensual() {
        if (numMeses > 6) {
            return 9.99;
        } else {
            return 11.99;
        }
    }

    @Override
    public String getDescripcion() {
        return "Plan Básico";
    }
}
