import java.util.Scanner;//importo la libreria Scanner
public class Ej1 {
    public static void main(String[] args) {
        int numero;//defino variable
        String resultado;
        Scanner miescaner = new Scanner (System.in);
        System.out.println("Ingrese un numero: ");//pido un numero
        numero = miescaner.nextInt();

        resultado = numero >0?"El numero es positivo":numero ==0?"El numero es cero":"El numero es negativo";//operador ternario
        System.out.println(resultado);//imprimo el resultado

        /*if (numero > 0) {//condicional
            System.out.println("El numero es positivo");//si el numero es positivo imprime esto 
        }
        else if (numero == 0) {//si el numero es 0 imprime esto 
            System.out.println("El numero es cero");
        }
        else{
            System.out.println("El numero es negativo");//si el numero es negativo imprime esto 


        }*/        
        miescaner.close();//cierro el scanner
    }
    
}