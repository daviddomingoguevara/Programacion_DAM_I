import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la base del triángulo: ");
        double base = scanner.nextDouble();

        System.out.print("Ingrese la altura del triángulo: ");
        double altura = scanner.nextDouble();

        if (base <= 0||altura<=0){
            System.out.println("Los datos introducidos no son válidos");
        } else{
            double resultado = (base+altura)/2;
            System.out.println("El área del triángulo es de "+resultado+" metros cuadrados");
        }

        scanner.close();
    }
}