public class Vendedor {
    //atributos
    public String nombre;
    private String email;
    int kilometrajeAutorizado;

    //constructor
    public Vendedor(String nombre, String email, int kilometrajeAutorizado){
        this.nombre=nombre;
        this.email=email;
        this.kilometrajeAutorizado=kilometrajeAutorizado;
    }

    public Vendedor(String nombre, String email){
        this(nombre, email, 50000);
    }
    

    //metodos

    //setters
    public void setKilometrajeAutorizado(int newKilometrajeAutorizado){
        kilometrajeAutorizado= newKilometrajeAutorizado;

    }


    
    //getters
    public String getEmail(){
        return email;
    }
}
