public abstract class Personaje {
    
    String nombre;
    int nivel;
    int vida;

    public Personaje(String nombre, int nivel, int vida) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.vida = vida;
    }
    // Getter para obtener el nombre del personaje
    public String getNombre(){
        return nombre;
    }

    // Método abastracto
    public abstract void habilidadEspecial();


    // Método abstracto
    public abstract void vidaTotal();

    // convierte el objeto en texto
    @Override
    public String toString() {
        return "Personaje [nombre=" + nombre + ", nivel=" + nivel + "]";
    }
    }


