public class AppEmpleado {
    public static void main(String[] args) {
        
        Empleado emp1 = new Empleado("pepe", 2000.0, "programador");
        
        emp1.mostrarInformacion();
        emp1.aumentarSueldo(50);
        emp1.mostrarInformacion();
    }
    
}
