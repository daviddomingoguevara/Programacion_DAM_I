
public class Persona {

    public static void verificarEdad(int edad) throws EdadNoValidaExceptcion {
        //si la edad es menor
        if (edad < 18) {

            throw new EdadNoValidaExceptcion("Debe ser mayor de edad");
        }
        System.out.println("Edad válida");

    }

    public static void main(String[] args) {
        try {
            verificarEdad(15);
        } catch (EdadNoValidaExceptcion e) {
            System.out.println(e.getMessage());
        }
    }
}
