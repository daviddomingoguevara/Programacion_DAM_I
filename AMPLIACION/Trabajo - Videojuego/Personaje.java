public abstract class Personaje {
    String nombre;
    int nivel;


    public Personaje(String nombre, int ivel) {
        this.nombre = nombre;
        this.nivel = nivel;
    }

    public String getNombre(){
        return nombre;
    }

    // Método abastracto
    public abstract void habilidadEspecial();
    }


