public class Natacion extends DIndividual implements DAcuatico {
    private int posicionFinal;

    public Natacion(String nombre, int posicionFinal) {
        super(nombre);
        this.posicionFinal = posicionFinal;
    }

    @Override
    public void enAgua() {
        // TODO Auto-generated method stub
        System.out.println("El deporte se desarrolla en el agua");
    }

    @Override
    public void iniciarCompetencia() {
        // TODO Auto-generated method stub
        System.out.println("Natación");
        System.out.println("Se ha iniciado la carrera");

    }

    public void podio(int posicionFinal) {
        System.out.println("Has quedado en el puesto " + posicionFinal);
    }

    @Override
    public void juegoLimpio() {
        // TODO Auto-generated method stub
        System.out.println("Juego limpio");
    }

}