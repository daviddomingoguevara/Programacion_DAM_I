import java.util.Scanner;//importo la libreria Scanner
public class Ej2 {
    public static void main(String[] args) {
        int num1, num2, num3;//defino variable
        String resultado;
        Scanner miescaner = new Scanner (System.in);

        System.out.println("Ingrese el primer numero: ");//pido el primer numero
        num1 = miescaner.nextInt();
        System.out.println("Ingrese el segundo numero: ");//pido el segundo numero
        num2 = miescaner.nextInt();
        System.out.println("Ingrese el tercer numero: ");//pido el tercer numero
        num3 = miescaner.nextInt();

        resultado = num1<num2&& num1<num3?"El numero 1 ("+num1+")es el menor de todos":num2<num3&&num2<num1?"El numero 2 ("+num2+") es el menor de todos":"El numero 3 ("+num3+") es el menor de todos";//operador ternario
        System.out.println(resultado);//imprimo el resultado
        miescaner.close();//cierro el scanner
    }
}
