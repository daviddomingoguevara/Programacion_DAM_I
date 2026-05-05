import java.time.LocalDate;

public class Factura {

    private static int contadorFacturas = 1;

    private final int numeroFactura;
    private final LocalDate fechaEmision;
    private LocalDate fechaPago;
    private final double importe;

    public Factura(double importePresupuesto) {

        this.numeroFactura = contadorFacturas++;
        this.fechaEmision = LocalDate.now().plusDays(1);
        this.fechaPago = fechaEmision.plusMonths(3);
        this.importe = importePresupuesto * 1.21; // IVA 21%
    }

    public void setFechaPago(LocalDate nuevaFechaPago) {
        if (nuevaFechaPago.isAfter(fechaEmision)) {
            this.fechaPago = nuevaFechaPago;
        } else {
            System.out.println("La fecha de pago debe ser posterior a la fecha de emisión.");
        }
    }

    public double getImporte() {
        return importe;
    }

    @Override
    public String toString() {
        return "Factura [numeroFactura=" + numeroFactura + ", fechaEmision=" + fechaEmision + ", fechaPago=" + fechaPago
                + ", importe=" + importe + "]";
    }
}
