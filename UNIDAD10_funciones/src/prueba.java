public class prueba{
    public static void main(String[] args){
        //llamamos a la funcion tresSAludos
        boolean salida;

        salida = saludo ("Pepe");
        System.out.println(salida);
        String salida2;
        salida2=saludo2();
        System.out.println(salida2);

        System.out.println(saludo2().toLowerCase());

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
            System.out.println("Hasta luego!");
        }
        //la funcion retorna un booleano




        return resultado;
    }
    public static String saludo2() {
        System.out.println("hola hola desde saludo 2");
        return "hola desde saludo 2";

    }

}