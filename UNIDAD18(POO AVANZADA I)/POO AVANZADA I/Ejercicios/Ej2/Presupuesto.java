import java.time.LocalDate;

public class Presupuesto {

    private String estado; // "CREADO", "CONFIRMADO", "CANCELADO"
    private final LocalDate fechaPresupuesto;
    private double importe;
    private Factura factura; // composición
    private String nombre;

    public Presupuesto(String nombre, double importe) {
        this.estado = "CREADO";
        this.fechaPresupuesto = LocalDate.now();
        this.importe = importe;
        this.nombre=nombre;
    }

    public void confirmarPresupuesto() {

        if (estado.equalsIgnoreCase("CANCELADO")) {
            System.out.println("No se puede confirmar: el presupuesto está cancelado.");
            return;
        }

        if (estado.equalsIgnoreCase("CONFIRMADO")) {
            System.out.println("El presupuesto ya está confirmado.");
            return;
        }

        estado = "CONFIRMADO";
        factura = new Factura(importe); // se genera automáticamente

        System.out.println("Presupuesto confirmado y factura generada.");
    }

    public void cancelarPresupuesto() {

        if (estado.equalsIgnoreCase("CONFIRMADO")) {
            System.out.println("No se puede cancelar: ya está confirmado.");
            return;
        }

        if (estado.equalsIgnoreCase("CANCELADO")) {
            System.out.println("El presupuesto ya está cancelado.");
            return;
        }

        estado = "CANCELADO";
        System.out.println("Presupuesto cancelado.");
    }

    public Factura getFactura() {
        if (estado.equals("CONFIRMADO")) {
            return factura;
        }
        return null;
    }

    @Override
    public String toString() {
        return "Presupuesto [estado=" + estado + ", fechaPresupuesto=" + fechaPresupuesto + ", importe=" + importe
                + ", factura=" + factura + ", nombre=" + nombre + "]";
    }
}
