
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Introduce dos números");
            System.out.println("Introduce el primer número");
            int a = sc.nextInt();
            System.out.println("Introduce el segundo número");
            int b = sc.nextInt();
            double resultado = a / b;

        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre 0");
        } catch (InputMismatchException i) {
            System.out.println("Has introducido un caracter no válido");
        } catch (Exception o) {
            System.out.println("Ha ocurrido un error");
            
        }finally{

            System.out.println("El programa sigue");
            sc.close();
        }
       

    }
}
