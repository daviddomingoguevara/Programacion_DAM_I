import java.util.Arrays; // Utilizamos la clase arrays para ordenar, llenar, buscar, copair datos.
import java.util.Random; // Utilizamos el random para generar aleatoriedad en el número del juego
import java.util.Scanner; // Utilizamos el escáner para que el usuario escriba en la terminal

public class Powermind {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Inicializamos contadores para las estadísticas
        int puntos = 0;
        int partidasGanadas = 0;
        int intentosTotales = 0;
        int partidasPerdidas = 0;
        int partidasAbandonadas = 0;

        

        // Invocamos la función para que nos muestre el menú
        mostrarMenu();
        int opcion = sc.nextInt(); // Escáner para que el usuario introduzca su selección

        // Creamos un while que coge las 3 opciones del menu, si elige otro número se vuelve a pedir hasta que introduzca uno válido
        while (opcion != 1 || opcion != 2 || opcion != 3) {
            if (opcion == 1) {
                int resultado = empezarPartida(sc);// Se llama a la función que retornará un entero, que es el resultado de la partida
                                                    // Ponemos de parámetro el escáner para que el usuario introduzca datos en la función
                if (resultado == -1) { // Cuando el usuario seleccione -1, la partida se abandonará
                    partidasAbandonadas++;

                } else if (resultado == 0) { // Si el usuario obtiene el resultado 0 en las estadísticas, será porque se le han acabado los intentos
                    partidasPerdidas++;
                    intentosTotales += 5;

                } else { // El usuario solo puede obtener 1, 2 o 3 puntos, dependiendo de la facilidad que tenga para acertar el número
                    partidasGanadas++;
                    puntos += resultado; // Se van sumando (almacenando) los puntos de cada partida ganada
                    intentosTotales += (6 - resultado); // No hay forma de diferenciar cuando el usario acierta en menos de tres intentos, así que en esos casos siempre se contabilizan 3 intentos 
                }

            } else if (opcion == 2) { // Con la opción 2, el usuario podrá ver las estadísticas de sus intentos. 
                System.out.println("El usuario ha seleccionado la opcion 'Ver estadísticas'");
                mostrarEstadisticas(puntos, partidasGanadas, intentosTotales, partidasPerdidas, partidasAbandonadas);
                

            } else if (opcion == 3) { // Utilizamos else if para la opción finalizar partida, para finalizar el juego
                finalizarPartida();
                sc.close(); // Si el usuario decide acabar la partida, se cerrará el escáner, privando al usuario jugar una nueva partida sin antes volver a iniciar el programa.
                break; // A través del break salimos del bucle y el programa se acaba

            } else { // Utilizamos este else para cuando no introduce una opción válida en el menú
                System.out.println("Error, opciones válidas : 1, 2 o 3");
            }
            System.out.println(""); // Espacio en blanco
            mostrarMenu(); // Al acabar se vuelve a mostrar el menú
            opcion = sc.nextInt(); // Volvemos a dar opcion de que ponga un dato válido
        }

    }

    public static void finalizarPartida() { // Mensajes de salida del programa, cuando el usuario en el menú utiliza el número '3'.
        System.out.println("El usuario ha seleccionado la opción 'Finalizar juego'"); 
        System.out.println("Programa finalizado"); 


    }

    public static int empezarPartida(Scanner sc) {
        int[] arrayAleatorio = generarAleatorio();// Se genera un array aleatorio diferente para cada partida (número aleatorio)
        // System.out.println(Arrays.toString(arrayAleatorio)); -- Para conseguir terminar el código, estabamos mostrando el aleatorio en la terminal, para facilitar las "pruebas" del programa.

        int intentos = 0; //si supera los 5 se vuelve a la función prioncipal

        while (intentos < 5) {
            System.out.println("Introduce un dígito válido o bien introduce -1 para abandonar la partida");
            int num = sc.nextInt();

            if (num == -1) {
                System.out.println("El usuario ha introducido '-1'. Abandona la partida.");
                return -1; // De esta manera indicamos que ha abandonado la partida en la función principal
            }

            intentos++;

            int intento[] = new int[4]; // Creamos el array del intento del usuario

            int almacenado = validarNum(num, sc);//Función para comprobar que cada numero introducido es válido

            intento[0] = almacenado;//El número utilizado para iniciar la partida es utilizado como el primer número del array

            for (int i = 1; i < intento.length; i++) {// Inicializamos el contador en 1 porque ya tenemos el primer numero del array
                System.out.println("Introduce la cifra " + (i + 1) + " de tu intento:");
                intento[i] = sc.nextInt();
                validarNum(intento[i], sc);//volvemos a comprobar el número

            }

            if (Arrays.equals(intento, arrayAleatorio)) {//Esta función compara si los arrays son iguales, es decir, si ha acertado el usuario
                System.out.println("¡Enhorabuena, has acertado!");//En función de los intentos utilizados se otorga uan cantidad de puntos diferente
                if (intentos < 3) {
                    System.out.println("¡Has obtenido 3 puntos!");
                    return 3;
                } else if (intentos <= 4) {
                    System.out.println("¡Has obtenido 2 puntos!");
                    return 2;
                } else {
                    System.out.println("¡Has obtenido 1 puntos!");
                    return 1;
                }

            }

            mostrarCoincidencias(arrayAleatorio, intento);//Esta función muestra al usuario las 'pistas' para ver que números coinciden

            if (intentos == 5) {//Mensaje para notificar que ha superado el número de intentos y se vuelve al menú proincipal
                System.out.println("Se te han acabado los intentos. Has perdido");
                System.out.println("El numero secreto era: ");
                System.out.println(Arrays.toString(arrayAleatorio));
                
                return 0;
            }

        }

        return 0;

    }

    public static int validarNum(int num, Scanner sc) { // Se hace una función para verificar que la cifra esté comprendida etre 0 y 9.
        while (num > 9 || num < 0) {
            System.out.println("El número introducido no está entre 0 y 9. Introduce un dígito válido:");
            num = sc.nextInt();//Si no es válido vuelve a pedir el dato al juagador
        }

        return num;
    }

    public static void mostrarMenu() { // Creamos la función menú para que el usuario pueda elegir que quiere elegir

        // Sale el menú en la terminal
        System.out.println(" MENÚ PRINCIPAL "); // El menú se le muestra al usuario
        System.out.println("1. Iniciar partida"); // Si elige la 1 en la terminal, comenzará una nueva partida
        System.out.println("2. Ver estadísticas"); // Si elige la 2 en la terminal, verá las estadísticas
        System.out.println("3. Finalizar juego"); // Si elige la opción 3, el juego se acaba
        System.out.println(""); // Línea de separación en blanco
        System.out.println("Introduce una la opción deseada: ");
        System.out.println(""); // Línea de separación en blanco

    }

    public static void mostrarCoincidencias(int[] aleatorio, int[] intento) {
        System.out.println("Cifras introducidas: " + Arrays.toString(intento));
        
        for (int i = 0; i < 4; i++) { //Bucle para identificar los dígitos que están el mismo lugar en ambos arrays
            if (intento[i] == aleatorio[i]) { // Función que compara la posición de los dígitos de los intentos con los del aleatorio
                System.out.println("Las cifras en la posición correcta son: "+intento[i]);
                
            }
        }
        

        // Mostrar cifras correctas pero en otra posición
        for (int i = 0; i < 4; i++) { // Recorre el array intento 'letra i'
            if (intento[i] != aleatorio[i]) { // No nos interesa que esté en el mismo luga, por eso es diferente
                for (int j = 0; j < 4; j++) {//recorre elarray aleatorio ' letra j'
                    if (intento[i] == aleatorio[j] && i != j) {// La cifra es válida cuando es igual a alguna cifra del número secreto pero no está en la misma posición
                        System.out.println("Las cifras correctas pero en otra posición son: "+intento[i]);
                        break;//evita repetir el mismo número varias veces si aparece más de una vez, aunque no debería porque especificamos que el numero no debe contener duplicados
                    }
                }
            }
        }
      

    }

    public static int[] generarAleatorio() {

        Random aleatorio = new Random();
        int numeroSecreto[] = new int[4];//arrays de 4 posiciones
        int contador = 0;

        while (contador < numeroSecreto.length) {
            int num = aleatorio.nextInt(10); // número entre 0 y 9
            // Comprobar duplicado
            boolean repetido = false; // Creamos un boolean para que no salgan número repetidos
            for (int i = 0; i < contador; i++) { // Bucle para validar que no hay ningun número repetido
                if (numeroSecreto[i] == num) {
                    repetido = true;
                    break; // Si hay algún número repetido, se rompe el bucle
                }
            }
            // Si el número randomizado no se repite, se guarda el número
            if (!repetido) {
                numeroSecreto[contador] = num;
                contador++;
            }
        }
        
        return numeroSecreto;
    }


    public static void mostrarEstadisticas(int puntos, int partidasGanadas, int intentosTotales, int partidasPerdidas, int partidasAbandonadas) { // Creamos la función de estadísticas para que el usuario obtenga toda lainformación de su partida.
                                        

        // Creamos la lista de estadísticas que queremos que el usario vea
        System.out.println("Este es el menú de las estadísitcas");
        System.out.println("Puntos: " + puntos);
        System.out.println("Ganadas: " + partidasGanadas);
        System.out.println("Intentos totales: " + intentosTotales);
        System.out.println("Perdidas: " + partidasPerdidas);
        System.out.println("Abandonadas: " + partidasAbandonadas);
        System.out.println(""); // Esto es una línea en blanco para que sea mas visual el texto en la terminal.

    }
}