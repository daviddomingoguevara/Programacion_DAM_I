public class Gestor {
    //atributos
    public String nombre;
    private String telefono;
    double importeMax;

    //constructor
    public Gestor(String nombre, String telefono, double importeMax){
        this.nombre=nombre;
        this.telefono=telefono;
        this.importeMax=importeMax;
    }

    public Gestor(String nombre, String telefono){
        this.nombre=nombre;
        this.telefono=telefono;
        importeMax=10000;
        //equivalente: this(nombre, telefono, 10000);
    }

    //metodos

    //getters
    public String getTelefono(){
        return telefono;
    }
    
}
