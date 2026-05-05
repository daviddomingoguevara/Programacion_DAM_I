public class Alumno implements Comparable<Alumno>{
    private String nombre;
    private int edad;

    public Alumno( String nombre, int edad) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Alumno [nombre=" + nombre + ", edad=" + edad + "]";
    }

    //sobreescritura de compareTo (de la interfaz Comparable) para establecer el orden nattural por NOMBRE
    @Override
    public int compareTo(Alumno otro) {
        // TODO Auto-generated method stub
        //como el atributo nombre es un String, utiliza el compareTo ya implementado en String
        return this.nombre.compareTo(otro.getNombre());
    }
}