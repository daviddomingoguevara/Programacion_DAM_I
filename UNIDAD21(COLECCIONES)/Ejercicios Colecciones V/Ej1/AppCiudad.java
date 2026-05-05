
import java.util.LinkedHashSet;
import java.util.Set;

public class AppCiudad{

public static void main(String[] args) {
        // Usamos LinkedHashSet para mantener el orden de inserción
        Set<String> ciudadesVisitadas = new LinkedHashSet<>();
        CiudadesVisitadas c = new CiudadesVisitadas();

        // Probamos agregar ciudades
        try {
            c.agregarCiudad(ciudadesVisitadas, "Madrid");
            c.agregarCiudad(ciudadesVisitadas, "Barcelona");
            c.agregarCiudad(ciudadesVisitadas, "Valencia");
            c.agregarCiudad(ciudadesVisitadas, "Sevilla");

            // Intentamos agregar una ciudad repetida
            c.agregarCiudad(ciudadesVisitadas, "Madrid");

        } catch (CiudadYaVisitadaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Mostramos todas las ciudades
        c.mostrarCiudades(ciudadesVisitadas);

        // Demostración adicional
        System.out.println("=== Demostración adicional ===");
        LinkedHashSet<String> otrasCiudades = new LinkedHashSet<>();

        try {
            c.agregarCiudad(otrasCiudades, "París");
            c.agregarCiudad(otrasCiudades, "Londres");
            c.agregarCiudad(otrasCiudades, "Roma");
            c.mostrarCiudades(otrasCiudades);

            // Intento fallido de agregar ciudad repetida
            c.agregarCiudad(otrasCiudades, "París");

        } catch (CiudadYaVisitadaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}