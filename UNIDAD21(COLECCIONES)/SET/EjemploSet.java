
import java.util.HashSet;
import java.util.Set;

public class EjemploSet{
    public static void main(String[] args) {
        //creamos la referencia al conjunto
        Set<String> miHashSet = new HashSet<>();

        miHashSet.add("Manzana");
        miHashSet.add("Plátano");
        miHashSet.add("Pera");
        miHashSet.add("Manzana");

        if (!miHashSet.add("Manzana")) {
            System.out.println("El elemento ya existe");
            
        }
        
        System.out.println(miHashSet);
    }
}