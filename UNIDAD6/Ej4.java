import java.util.Scanner;

public class Ej4{/* Diseña un programa que solicite al usuario los valores
anteriores y determine si disponemos de alimento suficiente para cada animal.
En caso negativo, ha de calcular cuál es la ración que corresponde a cada uno
de los animales. */
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce la cantidad diaria de comida (kg)");
        double comidaDiaria = scan.nextDouble();

        System.out.println("Introduce el número de animales");
        int numAnimales = scan.nextInt();

        System.out.println("Introduce los kilos que come cada animal");
        double kilosPorAnimal = scan.nextDouble();

        double comidaNecesaria = numAnimales * kilosPorAnimal;

        if (comidaDiaria >= comidaNecesaria){
            System.out.println("Hay comida suficiente para cada animal.");
        } else {
            double racionPorAnimal = comidaDiaria / numAnimales;
            System.out.println("No hay comida suficiente. La ración por animal es: " + racionPorAnimal + " kg");
        }
        scan.close();
        

    }
}