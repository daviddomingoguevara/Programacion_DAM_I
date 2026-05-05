
public class Estudiante implements Comparable<Estudiante>{
    
     String nombre;
     String apellido;
     double nota;

    public Estudiante(String apellido, String nombre, double nota) {
        this.apellido = apellido;
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

      // Método compareTo para orden natural
    @Override
    public int compareTo(Estudiante otro) {
        int resultado = this.apellido.compareTo(otro.apellido);
        
        //si resultado = 0 significa que son iguales, entonces filtramos además por nombre
        if (resultado == 0) {
            resultado = this.nombre.compareTo(otro.nombre);
        }
        
        return resultado;
    }

    // toString para mostrar los datos
    @Override
    public String toString() {
        return nombre + " " + apellido + " - Nota: " + nota;
    }


    
}
