
import java.util.Scanner;//Invocamos la librería Scanner 

public class Ej1  {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a crear un programa que solicite al usuario palabra que empiecen por A ");
        System.out.println("Introduce palabras que empiecen por 'A': ");
        System.out.println("Si desea sair introduce la palabra 'Final'. ");
        String palabra = sc.nextLine();
        int puntuacion = 0;// iniciamos el contador de los puntos a 0

        while(!palabra.equals("Final")){//Se debe introduccir exactamente esa palabra
            //Si se introduce 'final' el programa finaliza
            boolean validacion = validaPalabra(palabra);
            if(validacion){
                puntuacion++;
            } else{
                puntuacion--;
            }

            System.out.println("Introduce una palabra: ");
            palabra = sc.nextLine();
                    
        }
        System.out.println("Se ha introducido la palabra 'Final'. ");
        System.out.println("Programa finalizado");
        System.out.println("¡Has obtenido "+puntuacion+" puntos!");//aquí hace un recuento de los puntos
        sc.close();//Tras finalizar el programa cerramos el escáner

    }

    public static boolean validaPalabra(String palabra){
        boolean resultado = false;//inicializamos la variable booleana
        char primeraLetra = palabra.charAt(0);//La posición 0 indica que coge la primera letra
        //Al utilizar 'char' nos aseguramos que solo se acepte 'A' mayúscula.
        //Si quisiesemos utilizar String lo que deberíamos de hacer es NO recurrir al método ignoreCase
        if(primeraLetra=='A'){//Como estamos utilizando cahr, Utilizamos doble igual y comillas simples
            System.out.println("¡Palabra Correcta! Suma 1 punto");
            resultado = true;
            return resultado;
        } 
        System.out.println("Palabra incorrecta, resta un punto.");
        return resultado;

    }

}
