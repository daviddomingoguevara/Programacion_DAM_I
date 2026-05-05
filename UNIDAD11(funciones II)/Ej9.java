import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Escribe una palabra para escribirla a la inversa: ");
    String cadena = sc.nextLine();

    //llamamos a la funcion
    String inversa = invertirCadena(cadena);
    System.out.println("La cadena '"+cadena+"' a la inversa es: "+inversa);

    sc.close();
    
    }

    public static String invertirCadena(String texto){     

        String invertida = "";//"inicializamos" esta variable string para que empiece a acumulñar
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);// a través de este operador las letras se van acumulandp de atrás a alante
        }
        return invertida;//lo ponemos fuera del for para no causar confusión/error
    }
}
