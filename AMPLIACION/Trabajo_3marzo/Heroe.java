public class Heroe extends Personaje {

    public Heroe(String nombre, int nivel) {
        super(nombre, nivel, 150);
    }

    @Override // método heredado de personaje
    public void habilidadEspecial() { 
        System.out.println("Habilidad especial: Patada heróica - Inflinge daño y aumenta su furia");
    }
    // método del héroe
    public void tomarPocion() {
        System.out.println("Se toma una poción pequeña que le regenera 1/4 de la vida");
    }
     @Override
    public void vidaTotal(){
        System.out.println("La princesa tiene " +vida + "de vida máxima");
    }

    

}
