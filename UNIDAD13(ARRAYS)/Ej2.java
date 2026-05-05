public class Ej2 {

    public static void main(String[] args) {
        int[]enteros = {1,2,3,4,5,6,7,8,9,10};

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