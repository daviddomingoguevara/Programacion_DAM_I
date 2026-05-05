public class AppEmpleados {

    public static void main(String[] args) {

        GestionEmpleados gestion = new GestionEmpleados();

        Empleado e1 = new Empleado("Ana", 28, 2000);
        Empleado e2 = new Empleado("Luis", 35, 2500);
        Empleado e3 = new Empleado("Carlos", 40, 3000);

        gestion.agregarEmpleado(e1);
        gestion.agregarEmpleado(e2);
        gestion.agregarEmpleado(e3);

        System.out.println("Antes del aumento:");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        gestion.aumentarSalarioEmpMayoresDe30(17);

        System.out.println("Después del aumento:");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        try {
            Empleado encontrado = gestion.buscarEmpleadoPorNombre("Luis");
            System.out.println("Empleado encontrado:");
            System.out.println(encontrado);

            gestion.buscarEmpleadoPorNombre("Pedro");

        } catch (EmpleadoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}