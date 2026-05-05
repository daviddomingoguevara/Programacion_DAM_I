public class Paypal extends MetodoPago{
    private String email;
    private double saldoDisponible;

    public Paypal(String email, double saldoDisponible, String titular) {
        super(titular);
        this.email = email;
        this.saldoDisponible = saldoDisponible;
    }

    @Override
    public boolean procesarPago(double importe) {
        // TODO Auto-generated method stub
        if (importe < saldoDisponible) {
            saldoDisponible -= importe;
            return true;

        } else {
            return false;
        }
    }

    public boolean validarCuenta(){

        return true;
    }

    public String obtenerEmail(){
        return email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible(double saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }
    
    
}
