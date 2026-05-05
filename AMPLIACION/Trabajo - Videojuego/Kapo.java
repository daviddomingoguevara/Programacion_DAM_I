public class Kapo extends Personaje {

    public Kapo(String nombre, int nivel){
        super(nombre, nivel);
    }
    @Override
    public void habilidadEspecial(){
        System.out.println("Llamada a los primos"); 
    }
}
