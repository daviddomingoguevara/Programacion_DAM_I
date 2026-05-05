
public class AppRectangulo {

    public static void main(String[] args) {

        //Referencias
        Rectangulo rectangulo1;

        rectangulo1 = new Rectangulo(8, 4);

        System.out.println("El perimetro del rectangulo es: " + rectangulo1.calcularPerimetro());
        System.out.println("El area del rectangulo es: " + rectangulo1.calcularArea());

    }
}
