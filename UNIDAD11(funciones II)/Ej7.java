import java.util.Scanner;

public class Ej7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una cadena de texto: ");
        String cadena = sc.nextLine();

        System.out.println("Introduce el carácter a buscar: ");
        char buscar = sc.next().charAt(0);

        boolean fin = buscaChar(cadena, buscar);
        System.out.println("El caracter "+buscar+" se encuntra en la cadena "+cadena+" : "+fin);

        sc.close();

       
        

        
    }

    public static boolean buscaChar(String texto, char caracter){
        boolean resultado = false;
        int longitud = texto.length();
        for(int i = 0; i<longitud; i++){
            char prueba = texto.charAt(i);
            
            if(caracter==prueba){
                resultado= true;
                break;//cuando encuentra el caracter igual se sale del bucle
            } 
            

        }
        return resultado;

    }
} 