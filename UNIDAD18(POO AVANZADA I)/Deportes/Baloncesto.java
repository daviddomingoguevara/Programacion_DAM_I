public class Baloncesto extends DColectivo implements DConBalon {

    public Baloncesto( String nombre, Arbitro arbitro) {
        super(nombre, arbitro);
    }

     @Override
    public void usarBalon() {
        // TODO Auto-generated method stub
        System.out.println("El deporte se juega con pelota");
    }

    @Override
    public void iniciarCompetencia() {
        // TODO Auto-generated method stub
        System.out.println("Baloncesto");
        System.out.println("Se ha iniciado el partido");
        
    }

   
}