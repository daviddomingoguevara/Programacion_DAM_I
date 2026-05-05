import java.util.HashSet;
import java.util.Set;

public class AppPersona {
    public static void main(String[] args) {
        Set<Persona> conjuntoPersonas = new HashSet<>();

        conjuntoPersonas.add(new Persona(18, "Pepe"));
        conjuntoPersonas.add(new Persona(20, "Pablo"));
        conjuntoPersonas.add(new Persona(55, "Juan"));
        conjuntoPersonas.add(new Persona(18, "Pepe"));

        System.out.println(conjuntoPersonas); 



    }
}
