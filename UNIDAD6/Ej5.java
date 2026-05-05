import java.util.Scanner; 
public class Ej5{//Crea una aplicación que solicite al usuario cuántos grados tiene un ángulo y muestre el equivalente en radianes. 
    public static void main(String[]args){
        final double PI = 3.1416;
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce los grados del ángulo");
        double grados = scan.nextDouble();

        if (grados <360){
            double radianes =  (grados*PI / 180);
        System.out.println("El equivalente en radianes es: " + radianes);
        scan.close();
        } else{
            grados = grados%360;
            double radianes = grados * (grados-(360*4))*PI / 180;
        System.out.println("El equivalente en radianes es: " + radianes);
            
        }
        double radianes = grados * (grados*PI / 180);
        System.out.println("El equivalente en radianes es: " + radianes);
        scan.close();
    }

}
