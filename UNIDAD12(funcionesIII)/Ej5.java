
import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una cadena de texto: ");
        String cadena = sc.nextLine();

        procesarPalindromo(cadena);

        sc.close();
        
    }

    public static String prepararCadena(String original){
        String depurada = original.trim().toLowerCase().replace(" ","");
        return depurada;

    }

    public static String invertirCadena(String preparada){
        String invertida = "";
        for (int i =preparada.length()-1; i>=0; i--){
            char letra = preparada.charAt(i);
            invertida += letra;
        }
        return invertida;


    }

    public static boolean esPalindromo(String preparada, String invertida){
        return preparada.equals(invertida);

    }

    public static void procesarPalindromo(String entradaUsuario){
        String preparada = prepararCadena(entradaUsuario);
        String inversa = invertirCadena(preparada);
        boolean palindromo = esPalindromo(preparada, inversa);
        System.out.println("La cadena original es: "+entradaUsuario);
        System.out.println("La cadena invertida es: "+inversa);
        System.out.println("La cadena depurada es: "+preparada);
        System.out.println("La cadena depurada coincide con la cadena invertida: "+palindromo);

        

    }

    
}
