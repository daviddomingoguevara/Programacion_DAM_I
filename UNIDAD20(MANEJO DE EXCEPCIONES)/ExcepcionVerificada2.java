import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExcepcionVerificada2 {
    public static void leerArchivo() throws FileNotFoundException{
        //instruccion que puede hacer saltar la excepcion
        FileReader archivo = new FileReader("datos.txt");
            System.out.println("Fichero abierto");

    }

    public static void main(String[] args) {
        
        try {
            leerArchivo();
        }
        //es posible 'capturar' varios tipos de excepcion
        //se evslúan en el orden en el que se han escrito
        catch (FileNotFoundException e) {

            System.out.println("El Fichero no existe");
        }
        catch(Exception e){
            System.out.println("Se ha producido una excepcion");
        }

        System.out.println("El programa continúa");

    }
}

