public class Estudiante {

    //ATRIBUTOS
    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;

    //constructor
    public Estudiante(String nombre, double nota1, double nota2, double nota3){
        this.nombre= nombre;
        this.nota1=nota1;
        this.nota2=nota2;
        this.nota3=nota3;
        
    }

    //sobrecarga del constructor, reutilizando el que ya existe
    public Estudiante(String nombre){
        this(nombre, 0, 0, 0);
    }

    //SETTERS para poder modificar los atributos (que son privados) desde fuera de la clase
    public void setNota1(double newNota1){
        if(newNota1< 0 || newNota1>10){
            System.out.println("No se puede introducir una nota negativa");
        }
        else{
            nota1 = newNota1;
        }
    }

    public void setNota2(double newNota2){
        if(newNota2< 0 || newNota2>10){
            System.out.println("No se puede introducir una nota negativa");
        }
        else{
            nota1 = newNota2;
        }
    }

    public void setNota3(double newNota3){
        if(newNota3< 0 || newNota3>10){
            System.out.println("No se puede introducir una nota negativa");
        }
        else{
            nota1 = newNota3;
        }
    }

    public void setNombre(String newNombre){
        nombre = newNombre;
    }


    //GETTERS para poder consultar los atributos (que son privados) fuera de la clase
    public String getNombre(){
        return nombre;
    }

    public double getNota1(){
        return nota1;
    }

    public double getNota2(){
        return nota2;
    }

    public double getNota3(){
        return nota3;
    }

    //metodos
    public double promedioNotas(){
        return ((nota1+nota2+nota3)/3.0);
    }
    
}
