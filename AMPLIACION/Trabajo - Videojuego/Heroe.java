public class Heroe extends Personaje {

    public Heroe(String nombre, int nivel) {
        super(nombre, nivel);
    }

    @Override
    public void habilidadEspecial() {
        System.out.println("Inflinge daño y aumenta su furia");
    }

    public void salvarPrincesa() {
        System.out.println("Voy a salvar a Sabina");

    }
}
