import java.util.scanner;
public class IfElse{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce un número del 1 al 10:");
        int numero = scanner.nextInt();

        if(numero = 0){
            System.out.println("El número " + numero + " es par.");
        } else if(numero==1){
            System.out.println("El número " + numero + " es impar.");
        }

        scanner.close();
    }
}