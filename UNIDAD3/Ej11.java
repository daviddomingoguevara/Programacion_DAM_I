import java.util.Scanner;
public class Ej11 {//Vamos a crear un programa que determine el nivel de un judoka según el color de su cinturón.
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        String color;
        String resultado;

        System.out.println("Ingrese el color de su cinturon(blanco/amarillo/otro): ");//pido un color para determinar el nivel del judoka
        color = miescaner.nextLine();//pido un color de cinturon

        resultado = color.equalsIgnoreCase("blanco")?"Nivel iniciación":color.equalsIgnoreCase("amarillo")?"Nivel iniciación":"Nivel Avanzado";//metodo para saber el nivel del judoka
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
    }
        
    
    
}