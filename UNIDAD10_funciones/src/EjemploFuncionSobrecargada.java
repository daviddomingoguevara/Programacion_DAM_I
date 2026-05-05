public class EjemploFuncionSobrecargada{
    public static void main (String[]args){
        saludo();
        saludo("naccho");
           
    }

    /*public static void saludo(){
        System.out.println("HOLAAA");
    }*/

    public static void saludo(String nombre){
        System.out.println("HOLAAA"+nombre.toUpperCase()+"!");
    }

    public static String saludo(){
        return "Holaaaaa   ";
}
}