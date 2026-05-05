
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExcepcionVerificada1 {

    public static void main(String[] args) {
        //se quiere acceder al fichero datos.txt con File Reader
        //el compilador detecta que con FileReader se pueden
        //lanzar excepciones, por lo tanto es obligatorio manejar
        //las excepciones en este método. Hay 2 opciones:
        //1.Manejar con try catch
        //2. Elevar/propagar la excepción al método invocador (throws)
        try {
            FileReader archivo = new FileReader("datos.txt");
            System.out.println("Fichero abierto");

        } catch (FileNotFoundException e) {

            System.out.println("El Fichero no existe");
        }

        System.out.println("El programa continúa");

    }
}
