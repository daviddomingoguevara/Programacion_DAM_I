import java.time.LocalDateTime;

public abstract class Usuario {
    private static int contadorId = 1;
    
    protected int id;
    protected String nombre;
    protected String email;
    protected String contrasena;
    protected LocalDateTime fechaRegistro;

    public Usuario(String nombre, String email, String contrasena) {
        this.id = generarIdUsuario();
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
        this.fechaRegistro = LocalDateTime.now();
    }


    
    public static int generarIdUsuario(){
        return contadorId++;

    }

    public static int getContadorId() {
        return contadorId;
    }

    public static void setContadorId(int contadorId) {
        Usuario.contadorId = contadorId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}