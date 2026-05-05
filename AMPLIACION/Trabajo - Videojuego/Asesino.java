public class Asesino extends Personaje {
    
    public Asesino(String nombre, int nivel) { 
        super(nombre, nivel); 
    }

    public void puñaladaGitana() {
        System.out.println(nombre+" le mete una puñalada gitana al enemigo");
        System.out.println("Infringe daño de sangrado e infeccion gitana");
    }
    
    @Override
    public void habilidadEspecial() { 
        System.out.println(nombre + " se prepara para matar a The Lion el tóxico y a David el de las domingas."); 
    }
}
