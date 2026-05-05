import java.util.Scanner;
public class Ej7{//vamos a crear un progrma para determinar si una persona es elegible para un préstamo
    public static void main (String []args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce el salario anual");//almacenamos la variable del salatio
        int salario = scan.nextInt();

        System.out.println("Introduce la antiguedad en años: ");//almacenamos la variable de la antiguedad
        int antiguedad = scan.nextInt();

        if(salario>=30000&&antiguedad>=5){//Si cumple estos requisitos el individuo será elegible para el préstamo
            System.out.println("Préstamo aprobado");
        } else if (salario<30000&&antiguedad>=10){
            System.out.println("Revisión especial requerida");


        } else{
            System.out.println("Préstamo denegado");

        }

        scan.close();

    }
}