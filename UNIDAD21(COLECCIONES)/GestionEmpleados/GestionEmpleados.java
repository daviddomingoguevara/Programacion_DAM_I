
import java.util.*;

public class GestionEmpleados {

    private ArrayList<Empleado> listaEmpleados;

    // Constructor
    public GestionEmpleados() {
        listaEmpleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
        System.out.println("Iterador de empleados creado");
    }

    public Iterator<Empleado> obtenerIteradorEmpleados() {
        return listaEmpleados.iterator();
    }

    public void aumentarSalarioEmpMayoresDe30(double porcentajeAumento) {
        Iterator<Empleado> iterador = obtenerIteradorEmpleados();

        while (iterador.hasNext()) {
            Empleado emp = iterador.next();

            if (emp.getEdad() > 30) {
                double nuevoSalario = emp.getSalario() * (1 + porcentajeAumento / 100);
                emp.setSalario(nuevoSalario);
            }
        }
    }

    public Empleado buscarEmpleadoPorNombre(String nombre) throws EmpleadoNoEncontradoException {
        for (Empleado emp : listaEmpleados) {
            if (emp.getNombre().equalsIgnoreCase(nombre)) {
                return emp;
            }
        }

        throw new EmpleadoNoEncontradoException("No se encontró ningún empleado con el nombre: " + nombre);
    }

  
}
