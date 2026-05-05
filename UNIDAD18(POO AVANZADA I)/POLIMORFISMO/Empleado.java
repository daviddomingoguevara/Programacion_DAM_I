public class Empleado extends Persona {
    private double salario;

    public Empleado(double salario, int edad, String nombre) {
        super(edad, nombre);
        this.salario = salario;
    }

    @Override
    public void saludo() {
        System.out.println("Hola! Soy un empleado");
    }

    @Override
    public String toString() {
        return "Empleado [nombre=" + nombre + ", salario=" + salario + ", edad=" + edad + "]";
    }

    
}
