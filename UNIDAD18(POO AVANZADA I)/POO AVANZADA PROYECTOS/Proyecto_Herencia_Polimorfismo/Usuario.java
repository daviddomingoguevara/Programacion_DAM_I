
import java.time.LocalDateTime;

public abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String email;
    protected String contrasena;
    protected LocalDateTime fechaRegistro;
    protected static int contadorId = 1;

    public Usuario(String contrasena, String email,  String nombre) {
        this.contrasena = contrasena;
        this.email = email;
        this.fechaRegistro = LocalDateTime.now();//se coge la fecha actual
        this.nombre = nombre;
        this.id=generarIdUsuario();
        
    }

    public static int generarIdUsuario(){
        return contadorId++;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }


    
}
 
