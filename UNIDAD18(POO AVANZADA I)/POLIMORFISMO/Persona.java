public class Persona {
    protected String nombre;
    protected int edad;

    public Persona(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public void saludo(){
        System.out.println("Hola! Soy una persona");
    }

    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
    }

  
    

}
