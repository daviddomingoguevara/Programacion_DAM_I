public abstract class MetodoPago{
    protected  String titular;

    public MetodoPago(String titular) {
        this.titular = titular;
    }

    public abstract boolean procesarPago(double importe);

}