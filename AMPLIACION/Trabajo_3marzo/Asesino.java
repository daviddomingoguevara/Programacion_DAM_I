public class Asesino extends Personaje {
    
    public Asesino(String nombre, int nivel) { 
        super(nombre, nivel, 100); 
    }
    
    @Override
    public void habilidadEspecial() { 
        System.out.println("Habilidad Especial: "+nombre + " se prepara para matar a The Lion el tóxico y a David el de las domingas."); 
    }

    @Override
    public void vidaTotal() {
        System.out.println("El asesino tiene "+vida+" de vida");
    }

    
}
