

public class Mesa {

    private int numero;
    private int capacidad;
    private boolean ocupada;

    public Mesa(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.ocupada = false;
    }

    public int getNumero() {
        return numero;
    }

    public boolean estaOcupada() {
        return ocupada;
    }

    public void ocuparMesa() {
        ocupada = true;
    }

    public void mostrarDatos() {
        System.out.println("Mesa nº: " + numero);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Estado: " + (ocupada ? "Ocupada" : "Libre"));
    }
}

