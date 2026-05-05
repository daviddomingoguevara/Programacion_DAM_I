public class Kapo extends Personaje {

    public Kapo(String nombre, int nivel){
        super(nombre, nivel, 120);
    }
    @Override
    public void habilidadEspecial(){
        System.out.println("Habilidad Especial: Llamada a los primos"); 
        System.out.println("En 5 minutos tiene a todo el barrio listo para luchar");
    }

     @Override
    public void vidaTotal(){
        System.out.println("El kapo tiene " +vida + "de vida máxima");
    }
    

}
