
import java.util.Scanner;

public class Ej3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una contraseña que debe tener mínimo 8 caracteres, al menos  una mayúscula y una minúscula, y al menos un dígito numérico: ");
        String contrasena = sc.nextLine();

        boolean fin = esContrasenaValida(contrasena);
        System.out.println("La contraseña es válida: "+fin);

    }

    //---------------------------------------------------------------------------------
    //FUNCIONES SECUNDARIAS 
 

    public static boolean tieneLongitudMinima(String password, int min) {
        return password.length() >= min;

    }

    public static boolean contieneMayuscula(String password) {
        String contrasenaMayus = password.toUpperCase();
        for (int i = 0; i < password.length(); i++) {
            char letra = password.charAt(i);
            char letraMayus = contrasenaMayus.charAt(i);

            /*if (letra == letraMayus) {
                return true;

            }*/
            return letra == letraMayus;

        }
        return false;
    }

    public static boolean contieneMinuscula(String password) {
        String contrasenaMinus = password.toLowerCase();
        for (int i = 0; i < password.length(); i++) {
            char letra = password.charAt(i);
            char letraMinus = contrasenaMinus.charAt(i);

            /*if (letra == letraMinus) {
                return true;

            }*/
            return letra == letraMinus;

        }
        return false;

    }

    public static boolean contieneDigito(String password) {
         for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isDigit(c)) {
                return true;

            
            }
        
        }
        return false;
    }
    //funcion que invoca todas las demás y dictamina si la contraseña es válida
    public static boolean esContrasenaValida(String password){
        int longitud = password.length();
        boolean criterio1 = tieneLongitudMinima(password, 8);
        boolean criterio2 = contieneMayuscula(password);
        boolean criterio3 = contieneMinuscula(password);
        boolean criterio4 = contieneDigito(password);
        if (criterio1&&criterio2&&criterio3&&criterio4){
            return true;
        }
        return false;

    }

    /*public static void iniciarValidacion(String password){
        
        boolean resultado;        
        return;

    }*/
}
