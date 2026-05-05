public class Autor {
    //atributos
    public String nombre;
    private final String email;
    int librosPublicados;

    //constructor
    public Autor(String nombre, String email, String librosPublicados){
        this.nombre=nombre;
        this.email=email;
        this.librosPublicados=0;
    }
    
    //metodos

    //getters
    public String getEmail(){
        return email;
    }

    //setters


    public int contadorLibros(){
        librosPublicados++;
        System.out.println("El numero de libros publicados es: "+librosPublicados);
        return librosPublicados;
    }

    public void mostrarInformacion(){
        System.out.println("Datos: "+nombre+" - "+email+" Libros publicados: "+librosPublicados);
    }

}
