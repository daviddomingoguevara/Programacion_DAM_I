import java.util.Random;
import java.util.Scanner;

public class EscalaMusical {
    public static void main(String[] args) {

        //Creamos el scanner para que el usuario pueda escribir en la terminal
        Scanner sc = new Scanner(System.in);
        // Utilizamos un random para generar aleatoriedad en el array 
        Random aleatorio = new Random();

        // Inicializamos el juego con estos comentarios
        System.out.println("¡Bienvenido al juego de la Escala Musical!");
        System.out.println("Escribe 'fin' para finalizar el juego.");

        // Agrupamos las notas en un arrays
        String[] notas = { "DO", "RE", "MI", "FA", "SOL", "LA", "SI" };
        // Agrupamos los valores que se van a utilizar en un array distinto
        String[] pasos = { "anterior", "siguiente" };

        int puntos = 0; // Inicializamos la primera variable

        String respuesta = ""; // Inicializamos otra variable más

        while (!respuesta.equals("FIN")) { //Mientras no introduzca la palabra 'fin' el usuario, el programa continúa 

            // Elegir nota y paso aleatoriamente DENTRO DEL BUCLE
            String notaActual = notas[aleatorio.nextInt(notas.length)];
            String paso = pasos[aleatorio.nextInt(pasos.length)];

            System.out.println("¿Cuál es la nota " + paso + " a " + notaActual + "?");
            respuesta = sc.nextLine().toUpperCase();

            if (respuesta.equals("FIN")) {
                break;
            }

            String notaCorrecta = obtenerNotaCorrecta(notaActual, paso);

            if (respuesta.equals(notaCorrecta)) {
                System.out.println("Felicidades, ha acertado, ¡¡estas que te sales !!"); 
                System.out.println("Obtienes 1 punto");
                puntos++;//Sumamos un punto al contador
            } else {
                System.out.println("La respuesta no es válida. La respuesta correcta era: " + notaCorrecta);
                System.out.println("Se resta 1 punto");
                puntos--;//Restamos un punto al contador
            }

            System.out.println("Puntos actuales: " + puntos);//Muestra los puntos que llevamos en el momento
        }

        System.out.println("Programa finalizado. Puntos obtenidos: " + puntos);

        sc.close(); // Cerramos el escáner de esta función
        
        
    }

    
    public static String obtenerNotaCorrecta(String notaActual, String paso) {

        String[] notas = { "DO", "RE", "MI", "FA", "SOL", "LA", "SI" };
        String respuesta ="";
        for (int i = 0; i < notas.length; i++) {
            if (notas[i].equals(notaActual)) {
                if (paso.equals("siguiente")) {
                    if(i==6){//En caso de que sea 'si' y al ser la última lista, damos la opción para que el programa no se atasque diciendo que es dos
                        respuesta = "DO"; // Caso excepción. Lo ponemos en mayúsculas porque previamente hemos utilizado 'toUpperCase para convertir todo a mayúsculas'             
                    }else{
                        respuesta = notas[i+1]; // Sumamos 1 al contador para que la palabra sea la SIGUIENTE a la preguntada
                    }
                    
                } else { // anterior
                    if(i==0){
                        respuesta = "SI"; // Caso excepción como antes. Lo ponemos en mayúsculas porque previamente hemos utilizado 'toUpperCase para convertir todo a mayúsculas'
                    } else {
                        respuesta = notas[i-1]; // Restamos 1 al contador para que la palabra sea la ANTERIOR a la preguntada
                    }
                }
                return respuesta;
            }
        }
        return ""; // Nunca debería llegar aquí. Lo ponemos para evitar error
    }
}
