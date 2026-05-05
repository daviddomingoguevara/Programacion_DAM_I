import java.util.Scanner;//importamos la libreria scanner

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Este es el juego de las 3 cadenas!!");
        System.out.println("Introduce una cadena de texto de 3 caracteres: ");
        System.out.println("Para salir introduce 'SSS'");
        String cadena = sc.nextLine();//a traves del scaner el usuario introduce la cadena de texto
        int puntos = 0;//inicializamos el contador de los puntos a 0

        while(!cadena.equals("SSS")){

            //llamamos a la funcion validacion
            boolean validacion = validaLongitud(cadena);
            if(validacion){
                puntos++;//Si la palabra es de 3 caracteres se suma un punto
            } else {
                puntos--;//Si la palabra NO es de 3 caracteres se resta un punto
            }
            
            System.out.println("Introduce una cadena de texto de 3 caracteres: ");
            cadena = sc.nextLine();

        }
        System.out.println("Programa finalizado.");//el usuario ha introducido la palabra sss y por tanto el programa sae acaba
        sc.close();
        System.out.println("Has obtenido "+puntos+" puntos.");

        

    }

    public static boolean  validaLongitud(String texto){
        boolean resultado = false;//inicializamos aqui la variable para posteriormente utilizarla dentro del if
        

        if(texto.length()==3){//aquí contemplamos la opcion de que la cadena sea de 3 caracteres, si es así entra dentro del if
            System.out.println("¡Dato correcto! +1 PUNTO");               
            resultado = true;
            return resultado;
        }
        System.out.println("¡Error en el dato! -1 PUNTO");               
        return resultado;
    }
    
}
