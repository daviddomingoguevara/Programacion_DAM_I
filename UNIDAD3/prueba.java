public class prueba{
    public static void main(String[] args){
        //llamamos a la funcion tresSAludos

    }
    //FUNCION SALUDO:prototipo + cuerpo
    public static boolean saludo (String nombre){//prototipo
        boolean resultado;

        //Si el nombre pasado como parametro no es salir se imprime el saludo + nombre
        if (!nombre.equals("salir")){
            System.out.println("Hola, "+nombre+" !");
            resultado=true;
        } else {
            resultado = false;
            System.out.println("Hasta luego!")
        }
        //la funcion retorna un booleano




        return resultado;
    }

}