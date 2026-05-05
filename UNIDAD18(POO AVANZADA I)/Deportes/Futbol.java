public class Futbol extends DColectivo implements DConBalon {

    public Futbol(String nombre, Arbitro arbitro) {
        super(nombre, arbitro);
    }

    @Override
    public void iniciarCompetencia() {
        System.out.println("Inicia el partido de fútbol.");
        arbitro.validarReglas();
    }

    @Override
    public void usarBalon() {
        System.out.println("Se usa balón de fútbol.");
    }
}