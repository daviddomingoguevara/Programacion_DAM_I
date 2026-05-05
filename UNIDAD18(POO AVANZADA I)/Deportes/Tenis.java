public class Tenis extends DIndividual implements DConRaqueta {

    private Arbitro arbitro;

    public Tenis(String nombre, Arbitro arbitro) {
        super(nombre);
        this.arbitro = arbitro;
    }

    @Override
    public void iniciarCompetencia() {
        System.out.println("Inicia partido de tenis.");
        if(arbitro != null) {
            arbitro.validarReglas();
        }
    }

    @Override
    public void usarRaqueta() {
        System.out.println("Se usa raqueta de tenis.");
    }

    @Override
    public void juegoLimpio() {
        // TODO Auto-generated method stub
        System.out.println("Juego limpio");
    }
}