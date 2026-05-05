public class TarjetaCredito extends MetodoPago {
    private String numTarjeta;
    private double limiteDisponible;

    public TarjetaCredito(double limiteDisponible, String numTarjeta, String titular) {
        super(titular);
        this.limiteDisponible = limiteDisponible;
        this.numTarjeta = numTarjeta;
    }

    @Override
    public boolean procesarPago(double importe) {
        // TODO Auto-generated method stub
        if (importe < limiteDisponible) {
            limiteDisponible -= importe;
            return true;

        } else {
            return false;
        }
    }

    public boolean validarTarjeta() {
        if(numTarjeta.length()>6){
            return true;
        }

        return false;
    }

    public String obtenerUltimos4Digitos() {
        String ultimos4digitos = "";

        for (int i = numTarjeta.length() - 1; i >= numTarjeta.length() - 4; i--) {

            ultimos4digitos = numTarjeta.charAt(i) + ultimos4digitos;
        }

        return ultimos4digitos;
    }

    public String getNumTarjeta() {
        return numTarjeta;
    }

    public void setNumTarjeta(String numTarjeta) {
        this.numTarjeta = numTarjeta;
    }

    public double getLimiteDisponible() {
        return limiteDisponible;
    }

    public void setLimiteDisponible(double limiteDisponible) {
        this.limiteDisponible = limiteDisponible;
    }

}
