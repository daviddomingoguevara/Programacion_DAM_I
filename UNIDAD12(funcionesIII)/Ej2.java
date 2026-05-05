import java.util.Scanner;

public class Ej2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer numero entero positivo: ");
        int num1 = sc.nextInt();

        System.out.println("Introduce el segundo numero entero positivo: ");
        int num2 = sc.nextInt();

         // Llamamos a la función para verificar si son amigos
        if (sonAmigos(num1, num2)) {
            System.out.println(num1 + " y " + num2 + " son números amigos.");
        } else {
            System.out.println(num1 + " y " + num2 + " no son números amigos.");
        }



    }

    // Función para calcular la suma de los divisores propios de un número
    public static int sumaDivisoresPropios(int num) {
        int suma = 0;
        // Verificamos los divisores desde 1 hasta num/2 (ya que los divisores son menores que num)
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {  // Si i es un divisor de num
                suma += i;
            }
        }
        return suma;
    }

    // Función para verificar si dos números son amigos
    public static boolean sonAmigos(int a, int b) {
        // Validaciones para asegurarse que los números sean positivos
        if (a <= 0 || b <= 0) {
            System.out.println("Ambos números deben ser enteros positivos.");
            return false;
        }

        // Calculamos la suma de divisores de a y b
        int sumaA = sumaDivisoresPropios(a);
        int sumaB = sumaDivisoresPropios(b);

        // Comprobamos la condición de números amigos
        return sumaA == b && sumaB == a;
    }
}