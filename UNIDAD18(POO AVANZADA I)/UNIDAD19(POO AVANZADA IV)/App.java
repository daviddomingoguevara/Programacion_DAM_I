public class App {

    static int totalAprobado = 0;
    static int totalRechazado = 0;

    static int contadorTarjeta = 0;
    static int contadorPaypal = 0;
    static int contadorTransferencia = 0;

    public static void ejecutarPago(MetodoPago metodo, double importe) {

        System.out.println("Procesando pago de " + importe);

        boolean aprobado = false;

        if (metodo instanceof TarjetaCredito) {

            contadorTarjeta++;
            System.out.println("Tipo: Tarjeta de crédito");

            TarjetaCredito t = (TarjetaCredito) metodo;

            
            if (t.validarTarjeta()) {
                aprobado = t.procesarPago(importe);

                if (aprobado) {
                    System.out.println("Últimos 4 dígitos: " + t.obtenerUltimos4Digitos());
                }
            }
            
            System.out.println("Límite disponible: "+t.getLimiteDisponible());
            

        } else if (metodo instanceof Paypal) {

            contadorPaypal++;
            System.out.println("Tipo: Paypal");

            Paypal p = (Paypal) metodo;

            if (p.validarCuenta()) {
                aprobado = p.procesarPago(importe);

                if (aprobado) {
                    System.out.println("Email: " + p.obtenerEmail());
                }
            }

        } else if (metodo instanceof TransferenciaBancaria) {

            contadorTransferencia++;
            System.out.println("Tipo: Transferencia bancaria");

            TransferenciaBancaria t = (TransferenciaBancaria) metodo;

            if (t.validarIBAN()) {
                aprobado = t.procesarPago(importe);

                if (aprobado) {
                    System.out.println("Banco: " + t.getBanco());
                }
            }

            
        }

        if (aprobado) {
            totalAprobado++;
            System.out.println("Pago APROBADO");
        } else {
            totalRechazado++;
            System.out.println("Pago RECHAZADO");
        }

        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        MetodoPago[] metodos = {
                new TarjetaCredito(500, "1234567890123456", "Pepe"),
                new Paypal("ana@email.com", 300, "Ana"),
                new TransferenciaBancaria("BBVA", "ES1234567890", 500, "Juan"),
                new TarjetaCredito(100, "9999888877776666", "Maria")
        };

        for (MetodoPago metodo : metodos) {
            ejecutarPago(metodo, 200);
        }

        System.out.println("Total aprobados: " + totalAprobado);
        System.out.println("Total rechazados: " + totalRechazado);

        System.out.println("Pagos Tarjeta: " + contadorTarjeta);
        System.out.println("Pagos Paypal: " + contadorPaypal);
        System.out.println("Pagos Transferencia: " + contadorTransferencia);


    }
}