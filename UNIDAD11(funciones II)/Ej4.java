import java.util.Scanner;

public class Ej4{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el valor que deseas elevar: ");
        int num = sc.nextInt();

        System.out.println("Introduce el valor de la potencia: ");
        int potencia = sc.nextInt();

        //llamamos a la funcion
        int resultado = calcularPotencia(num, potencia);
        System.out.println("El resultado es: "+resultado);

        sc.close();




    }

    public static int calcularPotencia(int numero, int exponente){
        int prueba = 1;
        for(int i= exponente; i>0; i--){
            prueba *= numero;
            
            System.out.println(prueba);

        }
                    return prueba;


    }
}