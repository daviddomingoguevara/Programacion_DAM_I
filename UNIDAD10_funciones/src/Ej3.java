import java.util.Scanner;

public class Ej3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el precio del articulo: ");
        double precio = sc.nextDouble();
        System.out.println("Introduce EL PORCENTAJE DE DESCUENTO (EN %): ");
        double impuesto = sc.nextDouble();
        System.out.println("Introduce EL tipo DE DESCUENTO (D/I): ");
        sc.nextLine();
        String tipo = sc.nextLine();

        //calcular total a través de la función
        double total = calcularTotal(precio, impuesto,tipo);
        System.out.println("El precio total es: " +total);

        sc.close();//Cerramos el escaner

    }

    public static double calcularTotal(double precio, double impuesto, String tipo){
        if(/*precio>0||impuesto>0||*/tipo.charAt(0)=='D'){
            return precio- (precio*(impuesto/100));
        } else if(/*precio>0||impuesto>0||*/tipo.charAt(0)=='I') {
            return precio+(precio*(impuesto/100));

        }else{
            return -999;
        }
    }
}