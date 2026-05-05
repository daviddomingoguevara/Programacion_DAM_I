import java.util.Iterator;
import java.util.Set;



public class CiudadesVisitadas {
    
    // Método para agregar ciudad al conjunto
    public static void agregarCiudad(Set<String> ciudades, String ciudad) 
            throws CiudadYaVisitadaException {
        
        if (ciudades.contains(ciudad)) {
            throw new CiudadYaVisitadaException("La ciudad '" + ciudad + 
                                               "' ya ha sido visitada anteriormente.");
        }
        ciudades.add(ciudad);
        System.out.println("Ciudad agregada: " + ciudad);
    }
    
    // Método para mostrar todas las ciudades usando iterador
    public static void mostrarCiudades(Set<String> ciudades) {
        if (ciudades.isEmpty()) {
            System.out.println("No hay ciudades registradas.");
            return;
        }
        
        System.out.println("=== Ciudades visitadas (en orden de visita) ===");
        Iterator<String> iterador = ciudades.iterator();
        int contador = 1;
        
        while (iterador.hasNext()) {
            System.out.println(contador++ + ". " + iterador.next());
        }
    }
    
    
}