public class TransferenciaBancaria extends MetodoPago {
    private String iban;
    private String banco;
    private double saldoCuenta;

    public TransferenciaBancaria(String banco, String iban, double saldoCuenta, String titular) {
        super(titular);
        this.banco = banco;
        this.iban = iban;
        this.saldoCuenta = saldoCuenta;
    }

    @Override
    public boolean procesarPago(double importe) {
        // TODO Auto-generated method stub
        if (importe < saldoCuenta) {
            saldoCuenta = saldoCuenta - importe-(importe*0.02);//se aplica una comision del 2 por ciento (0.02)
            return true;

        } else {
            return false;
        }

    }

    public boolean validarIBAN() {
        if(iban.length()>4){
            return true;
        }
        return false;
    }

    public String getIban() {
        return iban;
    }

    public String getBanco() {
        return banco;
    }

    public double getSaldoCuenta() {
        return saldoCuenta;
    }

    public void setSaldoCuenta(double saldoCuenta) {
        this.saldoCuenta = saldoCuenta;
    }

}
