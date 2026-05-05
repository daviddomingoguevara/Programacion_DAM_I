public class Ciclismo extends DIndividual implements DConVehiculo {
        private int posicionFinal;

    public Ciclismo(String nombre, int posicionFinal) {
        super(nombre);
        this.posicionFinal = posicionFinal;
    }

     @Override
    public void usarVehiculo() {
        // TODO Auto-generated method stub
        System.out.println("El deporte se desarrolla con un vehiculo (bici)");
    }

    @Override
    public void iniciarCompetencia() {
        // TODO Auto-generated method stub
        System.out.println("Ciclismo");
        System.out.println("Se ha iniciado la carrera");
        
    }

    @Override
    public void juegoLimpio() {
        // TODO Auto-generated method stub
        System.out.println("Juego limpio");
    }

    public void podio(int puesto) {
        System.out.println("Has quedado en el puesto: "+puesto);
    }
}