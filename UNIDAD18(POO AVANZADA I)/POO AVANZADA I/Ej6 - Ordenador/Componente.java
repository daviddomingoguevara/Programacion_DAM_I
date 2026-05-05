
public class Componente {

    private String nombre;
    private String marca;
    private int capacidad;

    public Componente(String nombre, String marca, int capacidad) {
        this.nombre = nombre;
        this.marca = marca;
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public String toString() {
        return "Componente [nombre=" + nombre + ", marca=" + marca + ", capacidad=" + capacidad + "]";
    }

}
