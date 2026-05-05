public class SuscripcionEstudiante extends Suscripcion {

    public SuscripcionEstudiante(String id, String nombre, int numMeses) {
        super(id, nombre, numMeses);
    }

    @Override
    public double calcularPrecioMensual() {
        double precio = 9.99;

        if (numMeses > 3) {
            precio *= 0.5;
        }

        return precio;
    }

    @Override
    public String getDescripcion() {
        return "Plan Estudiante";
    }
}
