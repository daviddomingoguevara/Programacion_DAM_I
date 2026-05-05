import java.util.*;

public class ColeccionesEjemplo {
    public static void main(String[] args) {
        //lista de entero
        //List <Integer> list = new ArrayList<>();
        List <Integer> lista = new LinkedList<>();


        long inicio = System.nanoTime();//momento actual

        for (int i = 0; i < 50000; i++) {
            lista.add(i);
            //añadir en la primera posición lista.add(0,1)
            
            
        }

        long fin = System.nanoTime();

        System.out.println("Tiempo transcurrido: "+(fin-inicio));//tiempo transcurrido
    }

    
}
