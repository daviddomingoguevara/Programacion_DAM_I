
import java.util.Comparator;

public class ComparadorVideojuegosporAnyo implements Comparator<Videojuego> {

    @Override
    public int compare(Videojuego o1, Videojuego o2) {
        // TODO Auto-generated method stub
        return Integer.compare(o1.getAnyo(), o2.getAnyo());
    }


    
}
