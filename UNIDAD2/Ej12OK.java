import java.util.Scanner;//Importamos la clase Scanner para leer la entrada del usuario
public class Ej12OK{
    public static void main(String[]args){
        int nota1, resultado, nota3;
        Scanner scan = new Scanner(System.in);//Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce el numero: ");//Solicitamos al usuario que ingrese un número entero
        nota1 = scan.nextInt();

        resultado = nota1>0?nota1:nota1*-1;//Si el número es positivo, el resultado será el mismo número, si es negativo, se multiplicará por -1 para obtener su valor absoluto.
        System.out.println("El valor absoluto es: "+resultado);//Mostramos el resultado al usuario
        scan.close();//Cerramos el objeto Scanner para liberar recursos

    }
}    