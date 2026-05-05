public class Cliente {

    public String nombre;
    private String identificador;
    private double saldo;

    // Atributo static
    public static int totalClientes = 0;

    public Cliente(String nombre, String identificador, double saldoInicial) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.saldo = saldoInicial;
        totalClientes++;
    }

    public String getIdentificador() {
        return identificador;
    }

    public double getSaldo() {
        return saldo;
    }

    // Actualizar saldo tras una compra
    public boolean actualizarSaldo(double importe) {
        if (saldo >= importe) {
            saldo -= importe;
            return true;
        } else {
            System.out.println("Saldo insuficiente.");
            return false;
        }
    }

    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre);
        System.out.println("ID: " + identificador);
        System.out.println("Saldo: " + saldo + " €");
    }
}
