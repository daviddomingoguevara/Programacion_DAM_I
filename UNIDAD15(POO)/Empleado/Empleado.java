public class Empleado {

    //ATRIBUTOS DE LOS EMPLEADOS
    String nombre;
    double sueldo;
    String puesto;

    //constructor (inicializa los atributos) Se utiliza con NEW
    public Empleado(String nombre, double sueldo, String puesto){//ocultacion del atributo
        //cada ate¡ributo se inicializa con el valor que le llega por parámetro
        this.nombre= nombre;
        this.sueldo=sueldo;
        this.puesto=puesto;

    }

    public void mostrarInformacion(){
        System.out.println("El empleado "+nombre+" tiene un sueldo de "+sueldo+" y su puesto es: "+puesto);
    }

    public void aumentarSueldo(double porcentaje){
        sueldo = sueldo*(1+porcentaje/100);
        
    }
    
}
