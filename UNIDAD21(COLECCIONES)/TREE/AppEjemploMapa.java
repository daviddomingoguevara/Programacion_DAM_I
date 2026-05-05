
import java.util.HashMap;

public class AppEjemploMapa {

    public static void main(String[] args) {
        //Uso de mapa(Hashmap) de String (clave valor, ambos String)

        HashMap<String, String> mapaString = new HashMap<>();

        mapaString.put("clave1", "lunes");
        mapaString.put("clave2", "martes");
        mapaString.put("clave1", "miercoles");//esto SOBREESCRIBE el valor anterior


        System.out.println(mapaString);

        //Uso de mapa de valores Integer, clave String
        HashMap<String, Integer> mapaEdades = new HashMap<>();
        mapaEdades.put("Juan", 23);
        mapaEdades.put("Elena", 18);

        System.out.println(mapaEdades);

        //mapa de personas, con clave String
        HashMap<String, Persona> mapaPersonas = new HashMap<>();
        mapaPersonas.put("12345A", new Persona("Pepe", 18));
        mapaPersonas.put("987654B", new Persona("Raúl", 25));

        System.out.println(mapaPersonas);

        //recorre el mapa con un foreach
        for (String dni : mapaPersonas.keySet()) {
            System.out.println(dni+" -> "+mapaPersonas.get(dni));
            
        }
    }

}
