public  class Vehiculo{
    //atributos 
    String matricula;
    public String marca;
    private int kilometraje;
    static private String empresa = "Rentacar";


    //constructor


    public Vehiculo(String matricula, String marca){
        this.matricula= matricula;
        this.marca= marca;
        kilometraje= 0;
    }

    public Vehiculo(String matricula, String marca, int kilometraje){
        this.matricula= matricula;
        this.marca= marca;
        this.kilometraje=kilometraje;
    }

    //constructor sobrecargado
    public Vehiculo(String matricula, int kilometraje){
        this(matricula, null, 0);
    }

    //metodos
    public int registrarKm(int cantidad){
        kilometraje = kilometraje + cantidad;
        return kilometraje;
    }

    public void  mostrarInformacion(){
        System.out.println("La empresa del coche es: "+empresa);
        System.out.println("El coche tiene un kilometraje de "+kilometraje+" kilómetros.");
        System.out.println("La marca del coche es: "+marca);
        System.out.println("La matricula del coche es: "+matricula);
    }


}