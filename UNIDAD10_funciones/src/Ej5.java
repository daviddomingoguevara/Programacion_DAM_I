import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero entero");
        //int numero = sc.nextInt();
        int n1 = 4;

        //acudimos a la funcion para calcular si es par
        boolean par = calcularPar(sc.nextInt());
        System.out.println(par);

        par = calcularPar(n1);
        System.out.println(par);

        par = calcularPar("holaa".length());//la longitud es 5 asi que es impar
        System.out.println(par);
        sc.close();

    }
    public static boolean calcularPar(int numero){
        boolean resultado= false;

        if(numero%2==0){
            resultado=true;
        }

        return resultado;

    }




}
