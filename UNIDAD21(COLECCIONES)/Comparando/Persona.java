public class Persona implements Comparable<Persona>{
    
    String nombre;
    int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    //ORDEN por edad. Se implementa la interfaz comparable, por lo tanto
    // en el método comparaTo tenemos que concretar cómo es el orden por el atributo edad(entero)

    @Override
    public int compareTo(Persona o) {
        // TODO Auto-generated method stub
        //utilizamos  el método estático de Integer para comparar ambas edades,
        // la de la persona actual actual y lka de la persona pasada pro parámetro
        return Integer.compare(this.edad, o.edad);
    }

    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
    }



    
}
