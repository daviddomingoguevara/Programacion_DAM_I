public class Waterpolo extends DColectivo implements DAcuatico{
    private int duracion;

    public Waterpolo(String nombre, Arbitro arbitro, int duracion) {
        super(nombre, arbitro);
        this.duracion = duracion;
    }

    @Override
    public void enAgua() {
        // TODO Auto-generated method stub
        System.out.println("El deporte se lleva a cabo en el agua");
    }

    @Override
    public void iniciarCompetencia() {
        // TODO Auto-generated method stub
        System.out.println("Se ha iniciado el partido de Waterpolo");
        
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "Waterpolo [nombre=" + nombre + ", duracion=" + duracion + "]";
    }


    
}
