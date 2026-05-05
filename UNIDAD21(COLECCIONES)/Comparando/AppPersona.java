import java.util.ArrayList;
import java.util.List;

public class AppPersona {
    public static void main(String[] args) {
        List <Persona> personas = new ArrayList<>();

        personas.add(new Persona("Bernardo", 25));
        personas.add(new Persona("Ana", 30));
        personas.add(new Persona("Luis", 20));
        //las personas se muestran por orden de inserción
        System.out.println(personas);

        //las personas tienen orden natural (predeterminado por edad)
        //con el método sort 
        /*Collections.sort(personas);
        System.out.println(personas);*/

        personas.sort(null);
        System.out.println(personas);

    }
}
