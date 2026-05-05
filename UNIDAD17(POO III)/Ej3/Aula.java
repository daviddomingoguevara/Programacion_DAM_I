public class Aula {
    // atributos
    public String nombre;
    int planta;
    static private int ocupacion;

    // constructor
    public Aula(String nombre, int planta, int ocupacion) {
        this.nombre = nombre;
        this.planta = planta;
        this.ocupacion = ocupacion;
    }

    // metodos

    // setters
    public void setOcupacion(int newOcupacion) {
        if (ocupacion > 0) {
            ocupacion = newOcupacion;
        } else {
            System.out.println("La ocupación no puede ser negativa.");
        }


    }

    //getters
    public String getNombre(){
        return nombre;
    }

    public int getPlanta(){
        return planta;
    }

    public int getOcupacion(){
        return ocupacion;
    }


}