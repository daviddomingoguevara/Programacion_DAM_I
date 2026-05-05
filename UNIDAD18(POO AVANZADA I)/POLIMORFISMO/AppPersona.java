import java.util.Arrays;

public class AppPersona {
    public static void main(String[] args) {
        Persona p1 = new Persona(33, "Pepe");

        Cliente c1 = new Cliente("C001", 18, "Marta");

        Empleado e1 = new Empleado(1200.5, 25, "Miguel");

        p1.saludo();
        c1.saludo();
        e1.saludo();

        Persona p2 = new Cliente("C002", 21, "Luis");
        p2.saludo();

        Persona [] personas = new Persona[3];
        personas[0]= p1;
        personas[1]= c1;
        personas[2]= e1;

        System.out.println(Arrays.toString(personas));
        
    }
    
}
