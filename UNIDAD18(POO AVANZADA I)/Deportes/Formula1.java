public class Formula1 extends DIndividual implements DConVehiculo {

    private int vueltas;

    public Formula1(String nombre, int vueltas) {
        super(nombre);
        this.vueltas = vueltas;
    }

    @Override
    public void iniciarCompetencia() {
        System.out.println("Inicia carrera de Formula 1 con " + vueltas + " vueltas.");
    }

    @Override
    public void usarVehiculo() {
        System.out.println("Se utiliza monoplaza de Formula 1.");
    }

    @Override
    public void juegoLimpio() {
        // TODO Auto-generated method stub
        System.out.println("Juego limpio");
    }

}