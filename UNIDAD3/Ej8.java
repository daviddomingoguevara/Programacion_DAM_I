import java.util.Scanner;
public class Ej8 {
    public static void main(String[] args) {
        Scanner miescaner = new Scanner (System.in);//defino variable
        int num1;
        String resultado;

        System.out.println("Ingrese tu nota como un numero entero: ");//pido un numero para posteritmente determinar la nota
        num1 = miescaner.nextInt();//pido un numero
        resultado = num1<=6&&num1>=0?"F":num1>=6&&num1<7?"D":num1>=7&&num1<8?"C":num1>=8&&num1<9?"B":num1>=9&&num1<10?"A":"Nota invalida";//operador ternario
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
    
    }
}