public class Profesor {
    //atributos
    public String nombre;
    String especialidad;
    private int cursosAsig;

    //constructor
    public Profesor(String nombre, String especialidad, int cursosAsig){
        this.nombre=nombre;
        this.especialidad=especialidad;
        this.cursosAsig=cursosAsig;
    }

    public Profesor(String nombre, String especialidad){
        this(nombre, especialidad, 0);
    }

    

   //getters

    public int getCursosAsig(){
        return cursosAsig;
    }

    //metodos
    public void incrementaCursos(){
        System.out.println("Se ha incrementado en 1 el número de curso asignados del profesor");
        cursosAsig++;
        

    }

    public void mostrarInformacion(){
        System.out.println("Información del profesor: "+nombre+" - "+especialidad+" - "+cursosAsig);    
    }

    


    
}
