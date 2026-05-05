import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una cadena de texto: ");
        String cadena = sc.nextLine();

        System.out.println("Introduce una silaba ( de dos caracteres) para comparar a la cadena: ");
        String silaba = sc.nextLine();

        boolean fin = buscaSilaba(cadena, silaba);
        System.out.println("Hay una silaba contenida en la cadena original: "+fin);

        
        
    }
    
    public static boolean buscaSilaba(String texto, String silaba){
        boolean resultado = false;
        int longitud = texto.length();
        char primeraLetra = silaba.charAt(0);
        char segundaLetra = silaba.charAt(1);
        for(int i = 0; i<longitud; i++){
            
            char prueba = texto.charAt(i);
            
            if(primeraLetra==prueba){
                if(texto.charAt(i+1)==segundaLetra)
                resultado= true;
                //break;//cuando encuentra el caracter igual se sale del bucle
            } 
            

        }
        return resultado;


    }
}
