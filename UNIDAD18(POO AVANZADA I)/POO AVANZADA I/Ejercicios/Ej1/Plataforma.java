import java.util.Arrays;

public class Plataforma {
    private Suscripcion[] suscripciones;
    private int contador;
    private String nombre;

    public Plataforma(String nombre, int tamanio) {
        this.nombre = nombre;
        suscripciones = new Suscripcion[tamanio];
        contador = 0;

    }

    public void addSuscripcion(Suscripcion s) {
        suscripciones[contador] = s;
        contador++;

    }

    public void mostrarSuscripciones() {
        for (int i = 0; i < contador; i++) {
            suscripciones[i].mostrarInfo();

        }

    }

    public double calcularIngresosMensuales() {
        double total = 0;

        for (int i = 0; i < contador; i++) {
            total += suscripciones[i].calcularPrecioMensual();
        }

        return total;
    }

    @Override
    public String toString() {
        return "Plataforma [suscripciones=" + Arrays.toString(suscripciones) + ", contador=" + contador + ", nombre="
                + nombre + "]";
    }

}
