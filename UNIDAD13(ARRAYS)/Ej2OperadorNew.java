
public class Ej2OperadorNew {

    public static void main(String[] args) {
        int[] enteros = new int[10];

          // Declarar 3 variables que referencian el mismo array
        int[] a = enteros;
        int[] b = enteros;
        int[] c = enteros;

        // Comprobar referencias
        System.out.println("Referencia de a: " + a);
        System.out.println("Referencia de b: " + b);
        System.out.println("Referencia de c: " + c);
    }
}
