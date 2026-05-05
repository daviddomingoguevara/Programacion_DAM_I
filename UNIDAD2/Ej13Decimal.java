import java.util.Scanner;//Importamos la clase Scanner para leer la entrada del usuario
public class Ej13 {
    public static void main(String[]args){
        int nota1, nota2, nota3, notaFinal;
        Scanner scan = new Scanner(System.in);//Creamos un objeto Scanner para leer la entrada del usuario
        System.out.println("Introduce la nota del primer trimestre: ");//Solicitamos al usuario que ingrese un número entero
        nota1 = scan.nextInt();
        System.out.println("Introduce la nota del segundo trimestre: ");//Solicitamos al usuario que ingrese un número entero
        nota2 = scan.nextInt();
        System.out.println("Introduce la nota del tercer trimestre: ");//Solicitamos al usuario que ingrese un número entero
        nota3 = scan.nextInt();

        notaFinal = (nota1 + nota2 + nota3) / 3;//Calculamos la nota final SOLO utilizando la parte entera
        System.out.println("La nota final es: " + notaFinal);
    }
}