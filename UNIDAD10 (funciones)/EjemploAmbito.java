public class EjemploAmbito{
    public static void main(String[]args){
        pruebaAmbito(88);
        int contadormain = 77;

    }

    public static void pruebaAmbito(int numero){
        //declaracion de la variable local a la funcion
        int cuentafunc= 3;
        int contadormain= 88;
        System.out.println("El valor de cuentafc es: "+cuentafunc);
        System.out.println("El valor del parametro es: "+numero);

    }
}