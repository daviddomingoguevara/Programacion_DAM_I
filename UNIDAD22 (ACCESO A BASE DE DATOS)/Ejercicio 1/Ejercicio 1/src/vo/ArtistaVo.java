package vo;

public class ArtistaVo {

    private int id;
    private String nombre;

    public ArtistaVo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "ArtistaVo [id=" + id + ", nombre=" + nombre + "]";
    }
}
