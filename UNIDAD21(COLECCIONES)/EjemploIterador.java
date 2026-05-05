
import java.util.ArrayList;
import java.util.Iterator;


public class EjemploIterador{
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Pepe");
        nombres.add("Carlos");
        nombres.add("María");
        nombres.add("Ana");

        Iterator<String> miIterator = nombres.iterator();
        
        while (miIterator.hasNext()) {
            System.out.println(miIterator.next().toUpperCase());

            
        }

        Iterator<String> iteratorDelete = nombres.iterator();

        while (iteratorDelete.hasNext()) {
            String nombre = iteratorDelete.next();
            if (nombre.equals("Carlos")) {
                iteratorDelete.remove();
                
            }
            


        }

        for (String nom : nombres) {
            System.out.println(nom);
            
        }
    }
}