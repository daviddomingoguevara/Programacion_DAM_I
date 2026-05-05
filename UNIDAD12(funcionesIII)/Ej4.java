import java.util.Scanner;

public class Ej4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la cadena a depurar: ");
        String cadena = sc.nextLine();

        analizarTexto(cadena);

        


        



        
    }

    public static String limpiarTexto(String texto){
        String cadenaLimpia="";
        texto.trim();
        for(int i=0; i<texto.length();i++){

            cadenaLimpia+= texto;

            

        }
        return cadenaLimpia;

        

    }


    public static int contarPalabras(String textoLimpio){
        return -888;

    }

    public static int contarVocales(String textoLimpio){
        String vocales =

    }

    public static void analizarTexto(String textoOriginal){
        String depurada = limpiarTexto(textoOriginal);
        System.out.println("La frase sin caracteres es: "+depurada);
        
        int palabras = contarPalabras(depurada);
        System.out.println("El numero de palabras de la oración depurada es: "+palabras);
        int vocales = contarVocales(depurada);
        System.out.println("El numero de vocales de la oración depurada es: "+vocales);



    }


}