import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el precio del articulo: ");
        double precio = sc.nextDouble();
        System.out.println("Introduce EL PORCENTAJE DE DESCUENTO (EN %): ");
        double impuesto = sc.nextDouble();

        //calcular total a través de la función
        double total = calcularTotal(precio, impuesto);
        System.out.println("El precio total es: " +total);

        sc.close();//Cerramos el escaner

    }

    public static double calcularTotal(double precio, double impuesto){
        if(precio>0||impuesto>0){
            return precio+ (precio*(impuesto/100));
        } else{
            return -1;
        }
    }
}
