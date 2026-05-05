public class Persona implements Saludable{
    String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void comer() {
        // TODO Auto-generated method stub
        System.out.println("Come saludable");
        
    }
    
    
}
