
import java.util.ArrayList;
import java.util.Collections;

public class AppVideojuego {

    public static void main(String[] args) {
        ArrayList<Videojuego> listaVideojuegos = new ArrayList<>();

        listaVideojuegos.add(new Videojuego(1971, 9, "Las aventuras de Jairo"));
        listaVideojuegos.add(new Videojuego(2003, 3, "Fifa 26"));
        listaVideojuegos.add(new Videojuego(2020, 7, "UFC 5"));

        //orden predeterminado
        System.out.println(listaVideojuegos);

        //ordenado por puntuacion descendente
        Collections.sort(listaVideojuegos);
        System.out.println("Ordenados por orden de puntuacion descendente: "+listaVideojuegos);

        

        //orden por orden de año ascendente
        Collections.sort(listaVideojuegos, new ComparadorVideojuegosporAnyo());
        System.out.println("Ordenados por año ascendente: "+listaVideojuegos);

    }
}
