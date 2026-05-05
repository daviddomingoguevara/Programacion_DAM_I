import java.util.Scanner;

public class Ej11 {

    public static void main(String[] args) {
        // Crear un array con 5 ciudades predefinidas
        String[] ciudades = {"Madrid", "Barcelona", "Sevilla", "Valencia", "Bilbao"};

        Scanner scanner = new Scanner(System.in);

        String ciudadIngresada;  // Variable para almacenar la ciudad ingresada por el usuario

        // Bucle para pedir al usuario ciudades hasta que ingrese "salir"
        // Se sigue pidiendo mientras la ciudad ingresada no sea "salir"
        do {
            System.out.println("Introduce el nombre de una ciudad (o 'salir' para terminar): ");
            ciudadIngresada = scanner.nextLine().toLowerCase();  // Convertir a minúsculas

            // Si el usuario no ha ingresado 'salir', se verifica si la ciudad está en el array
            if (!ciudadIngresada.equals("salir")) {
                // Buscar la ciudad en el array de ciudades
                boolean ciudadEncontrada = false;
                for (String ciudad : ciudades) {
                    if (ciudad.toLowerCase().equals(ciudadIngresada)) {
                        ciudadEncontrada = true;
                        break;
                    }
                }

                // Mostrar el resultado
                if (ciudadEncontrada) {
                    System.out.println("Ciudad encontrada.");
                } else {
                    System.out.println("Ciudad no encontrada.");
                }
            }

        } while (!ciudadIngresada.equals("salir"));  // Continuar hasta que el usuario ingrese "salir"

        scanner.close();
    }
}
