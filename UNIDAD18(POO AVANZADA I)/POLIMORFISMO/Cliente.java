public class Cliente extends Persona {

    protected String codCliente;

    public Cliente(String codCliente, int edad, String nombre) {
        super(edad, nombre);
        this.codCliente = codCliente;
    }

    @Override
    public void saludo() {
        System.out.println("Hola! Soy un cliente");
    }

    @Override
    public String toString() {
        return "Cliente [nombre=" + nombre + ", codCliente=" + codCliente + ", edad=" + edad + "]";
    }

    

    
    
}
