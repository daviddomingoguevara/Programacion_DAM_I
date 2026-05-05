
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class AppEjemploMapa {

    public static void main(String[] args) {
        //uso de mapa (hashmap) de String (clave valor, ambos string)

        HashMap<String, String> mapaString = new HashMap<>();
        mapaString.put("clave1", "lunes");
        mapaString.put("clave2", "martes");
        mapaString.put("clave1", "miercoles");

        System.out.println(mapaString);

        //uso de mapa de valores integer, clave String
        HashMap<String, Integer> mapaEdades = new HashMap<>();
        mapaEdades.put("juan", 23);
        mapaEdades.put("Marta", 18);
        System.out.println(mapaEdades);

        //mapa de personas, con clave String
        HashMap<String, Persona> mapaPersonas = new HashMap<>();
        mapaPersonas.put("123456A", new Persona(23, "David"));
        mapaPersonas.put("456678V", new Persona(18, "Marta"));
        mapaPersonas.put("456643M", new Persona(18, "Luis"));

        //imprime el mapa de personas
        System.out.println(mapaPersonas);

        //1º. FOREACH sobre las claves del mapa
        System.out.println("1. foreach sobre las claves");

        for (String clave : mapaPersonas.keySet()) {
            System.out.println(clave + " -> " + mapaPersonas.get(clave));

        }

        //2º FOREACH sobre los valores del mapa (cuando no interesa tratar las claves
        System.out.println("2. foreach sobre los valores");

        for (Persona p : mapaPersonas.values()) {
            System.out.println(p);

        }

        //3º FOREACH sobre las entradas (Map. Entry)
        System.out.println("3. foreach sobre las entradas");

        for (Map.Entry<String, Persona> entrada : mapaPersonas.entrySet()) {

            System.out.println(entrada.getKey() + " -> " + entrada.getValue());

        }

        //4º ITERADOR
        System.out.println("4. Iterador");

        Iterator<Map.Entry<String, Persona>> miIterador = mapaPersonas.entrySet().iterator();

        while (miIterador.hasNext()) {
            Map.Entry<String, Persona> ent = miIterador.next();
            System.out.println(ent.getKey() + " -> " + ent.getValue());

        }
    }

}
