/*Clase que utiliza tiopos genéricos */
public class EjemploContenedor <T>{
    //atributo de tipo genérico
    private T objeto;

    //no definimos constructor, se utilizará el constructor vacío de object

    public void setObjeto(T newObjeto){
        objeto = newObjeto;
    }

    public T getObjeto() {
        return objeto;
    }
}