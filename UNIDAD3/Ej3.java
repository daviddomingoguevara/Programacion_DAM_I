import java.util.Scanner;//importo la libreria Scanner
public class Ej3{
    public static void main(String[] args){
        Scanner miescaner = new Scanner (System.in);//defino variable
        int num1;
        String resultado;

        System.out.println("Ingrese la temperatura en grados centigrados: ");//pido la temperatura en grados centigrados

        num1 = miescaner.nextInt();//pido la temperatura en grados centigrados
        resultado = num1>30 || num1 ==30?"Hace calor":"Hace frio";//Dependiendo de la temperatura que ingrese el usuario imprimo si hace calor o frio
        System.out.println(resultado);//imprimo el resultado, si es mayor o igual a 30 hace calor, si es menor a 30 hace frio
        miescaner.close();//cierro el scanner

        
    }
}