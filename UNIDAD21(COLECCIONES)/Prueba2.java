
import java.util.ArrayList;
import java.util.List;

public class Prueba2 {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>(); 

        for (int i = 0; i < 100000; i++) {
            lista.add(i);
            //añadir en la primera posición lista.add(0,1)
            
            
        }

        long inicio = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            lista.get(50000);
            
            
        }

        

        long fin = System.nanoTime();

        System.out.println("Tiempo transcurrido: "+(fin-inicio));//tiempo transcurrido
    }
}
    

