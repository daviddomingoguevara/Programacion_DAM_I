public class CuentaCorriente {

    // Atributos
    String dni;
    public String nombreTitular;
    private double saldo;
    //atributo estático, esto es, de la clase, independiente de cualquier objeto
    static private String banco = "BBVA";

    // Constructor
    public CuentaCorriente(String dni, String nombreTitular, double saldo) {
        this.dni = dni;
        this.nombreTitular = nombreTitular;
        this.saldo = saldo;
        
    }

    // constructor sobrecargado
    public CuentaCorriente(String dni, double saldo) {
        this.dni = dni;
        this.saldo = saldo;
    }

    //constructor sobrecargados
    public CuentaCorriente(String dni, String nombre){
        this(dni, nombre, 0);
    }

    /*// setters
    public void setDni(String newDni) {

        dni = newDni;
    }

    public void setNombreTitular(String newNombreTitular) {
        nombreTitular = newNombreTitular;
    }

    public void setSaldo(int newSaldo) {
        saldo = newSaldo;
    }

    // getters
    public String getDni() {
        return dni;

    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public double getSaldo() {
        return saldo;
    }*/

    // metodos
    public boolean sacarDinero(int  cantidad) {
        if (saldo > 0) {
            saldo = saldo - cantidad;
            System.out.println("el saldo es: " + saldo);
            return true;

        }
        System.out.println("no hay suficiente saldo como para llevar a cabo una retirada");

        return false;
    }

    public double ingresarDinero(double cantidad) {
        

        return (saldo + 100);
    }

    public int mostrarInformacion(int saldo) {
        System.out.println(nombreTitular+" - "+dni+" - " + saldo);

        return saldo;
    }

    
}