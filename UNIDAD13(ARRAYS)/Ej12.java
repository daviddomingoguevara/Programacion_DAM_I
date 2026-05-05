import java.util.Scanner;

public class Ej12 {
    public static void main(String[] args) {
         // Crear un array con 5 ciudades predefinidas
        String[] ciudades = {"Madrid", "Barcelona", "Sevilla", "Valencia", "Bilbao"};

        Scanner scanner = new Scanner(System.in);

        String ciudadIngresada;  // Variable para almacenar la ciudad ingresada por el usuario

        int contadorM =0;
        int contadorB =0;
        int contadorS =0;
        int contadorV =0;
        int contadorBi =0;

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
                    if (ciudadIngresada.equals("madrid")){
                        contadorM++;
                        System.out.println("La ciudad "+ciudadIngresada+" ha sido introducida "+contadorM+ " veces.");
                    }else if (ciudadIngresada.equals("barcelona")){
                        contadorB++;
                        System.out.println("La ciudad "+ciudadIngresada+" ha sido introducida "+contadorB+ " veces.");
                    } else if (ciudadIngresada.equals("valencia")){
                        contadorV++;
                        System.out.println("La ciudad "+ciudadIngresada+" ha sido introducida "+contadorV+ " veces.");
                    } else if (ciudadIngresada.equals("sevilla")){
                        contadorS++;
                        System.out.println("La ciudad "+ciudadIngresada+" ha sido introducida "+contadorS+ " veces.");
                    } else if (ciudadIngresada.equals("bilbao")){
                        contadorBi++;
                        System.out.println("La ciudad "+ciudadIngresada+" ha sido introducida "+contadorB+ " veces.");
                    }
                   
                } else {
                    System.out.println("Ciudad no encontrada.");
                }
            }

        } while (!ciudadIngresada.equals("salir"));  // Continuar hasta que el usuario ingrese "salir"

        scanner.close();
    }
    
}
