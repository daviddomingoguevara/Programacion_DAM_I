

public class Libro {
    //atributos
    public String titulo;
    String isbn;
    private boolean disponible;
    public int totalLibros;
    public static int cuentaLibros = 0;
    

    //constructor
    public Libro(String titulo, int totalLibros){
        this(titulo, true, totalLibros);
        
    }

    public Libro(String titulo, boolean disponible, int totalLibros){
        this.titulo=titulo;
        this.totalLibros=totalLibros;
        this.disponible=disponible;

        cuentaLibros++;

    }


    //metodos
    public int contadorLibros(){
        cuentaLibros++;
        return cuentaLibros;
    }

    public boolean prestarLibro(){
        if(disponible){
            System.out.println("El libro esta libre. Se puede prestar.");
             disponible=false;
             return disponible;
        }
        System.out.println("El libro ya está prestado.");
        return disponible;
    }

    public void mostrarInformacion(){
        System.out.println("El titulo del libro es: "+titulo);
        System.out.println("El libro esta disponible: "+disponible);
        System.out.println("El total de libros es: "+cuentaLibros);

        
    }
}
