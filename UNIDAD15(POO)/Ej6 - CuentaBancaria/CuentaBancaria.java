public class CuentaBancaria {
    int numCuenta;
    int saldo;
    String titular;
    boolean retirada;

    public CuentaBancaria(int numCuenta, int saldo, String titular){
        this.numCuenta=numCuenta;
        this.saldo=saldo;
        this.titular=titular;
    }

    //metodos
    public int retirada(){
        return saldo-100;
    }

    public int deposito(){
        return saldo+100;
        
    }
    
}
