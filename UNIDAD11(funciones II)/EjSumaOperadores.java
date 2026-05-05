import java.util.Scanner;

public class EjSumaOperadores{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a crear un programa que ");
        System.out.println("Introduce el primer nu,ero entero");
        int num1 = sc.nextInt();

        System.out.println("Introduce el segundo nu,ero entero");
        int num2 = sc.nextInt();

        System.out.println("Introduce el operador deseado(+,-,*) si no es deseado, introduce cualquier otro numero");
        String operador = sc.nextLine();

        //llamamos a la funcion
        if(operador.charAt(0)=='+'&&operador.charAt(0)=='-'&&operador.charAt(0)=='*'){
             int resultado = suma(num1, num2, operador);
            System.out.println("El resultado es: "+resultado);
        }else{
            int resultado = suma(num1, num2);
        }




        
        
    }

    public static int suma(int a, int b){//funcion tres parametr0s
        int resultado;
        resultado = num1+num2;


    }
    public static int suma(int a, int b, String operador){//funcion tres parametros
        int resultado;
        

    }

}
