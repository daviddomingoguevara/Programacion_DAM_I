import java.util.Scanner;

public class Ej3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // solicitamos las variables
        System.out.println("Introduce la cantidad de numeros aleatorios");
        int cantidad = sc.nextInt();
        System.out.println("Introduce el máximo");
        int max = sc.nextInt();
        System.out.println("Introduce el mínimo");
        int min = sc.nextInt();

        if (validarCant(cantidad)) { //si el numero es valido se muestran los aleatorios por consola
            aleatorios(cantidad, min, max);
        } else { //si el numero no es valido no notifica
            System.out.println("Error: la cantidad debe ser mayor o igual a 0.");
        }
        sc.close();
    }

    public static boolean validarCant(int cantidad) { //verificamos que el numero sea valido
        return cantidad>=0;
    }

    public static void aleatorios(int cantidad, int max, int min) {
        for (int i = 0; i < cantidad; i++) { //se generan numeros aleatorios hasta llegar a la cantidad
            int randomNum = (int) (Math.random() * (max - min + 1)) + min;
            System.out.println(randomNum);
        }
    }

    public static void aleatorios(int cantidad) { //creo otra funcion que se llame igual para la sobrecarga
        for (int i = 0; i < cantidad; i++) { //se generan numeros aleatorios hasta llegar a la cantidad
            double randomNum = Math.random();
            System.out.println(randomNum);
        }
    }
}
