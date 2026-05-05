public class AppContenedor {
    public static void main(String[] args) {

        //creamos una instancia concretando el tipo genérico a Integer
        EjemploContenedor <Integer> contenedor = new EjemploContenedor<>(); //equivalente a EjemploContenedor

        contenedor.setObjeto(5);

        Integer numeroEntero;//declaración de una variable que va a recoger el dato almacenado en el objeto 'contenedor'
        System.out.println(contenedor.getObjeto());

        //-------------------------------------------------

        numeroEntero = contenedor.getObjeto()+4;
        System.out.println(numeroEntero);

        EjemploContenedor<String> contenedorTXT = new EjemploContenedor<>();

        contenedorTXT.setObjeto("prueba");

        //el atributo del objeto contenedorTXT ahora es un String, por lo que puedo invocar a los métodos de String
        System.out.println(contenedorTXT.getObjeto().toUpperCase());
    }
}
