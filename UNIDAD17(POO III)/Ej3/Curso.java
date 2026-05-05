public class Curso {
    //atributos
    String nombreCurso;
    String codCurso;
    String profesor;
    int aula = 1;

    public Curso(String nombreCurso, String codCurso, String profesor, int aula){
        this.nombreCurso=nombreCurso;
        this.codCurso=codCurso;
        this.profesor=profesor;
        this.aula=aula;
    }

    //metodos
    public void asignarAula(){
        System.out.println("Se ha asignado a este curso el aula A"+aula);
        aula++;

    }

    public void asignarProfesor(){
        System.out.println("Se ha asignado a este curso el profesor A"+profesor);
        

    }

    public void consultarDatos(){
        System.out.println("Datos del curso");
    }
    
    
    
}
