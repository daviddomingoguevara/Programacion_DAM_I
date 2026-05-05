
public class Coche {

    //ATRIBUTOS (CARACTERÍSTICAS/DATOS)
    String marca;
    String modelo;
    int anyoFabrica;
    int numPuertas;

    //CONSTRUCTOR, para crear/instanciar objetos de esta clase
    public Coche(String marca, String modelo, int anyioFabrica, int numPuertas) {
        //se inicializan los atributos de la clase con el valor que se utilicen en el constructor (llamada con new())
        this.marca = marca;
        this.modelo = modelo;
        this.anyoFabrica = anyioFabrica;
        this.numPuertas = numPuertas;

    }

    //SOBRECARGA DEL CONSTRUCTOR, para poder crear un coche solo con marac y modelo
    public Coche(String marca, String modelo){
        this.marca = marca;
        this.modelo= modelo;
        this.anyoFabrica=1900;
        this.numPuertas=0;
    }

    //METODOS(COMPORTAMIENTO)
    public void arrancar() {
        System.out.println("El coche "+marca+" - "+modelo+" está arrancando");
    }

    public void acelerar() {
        System.out.println("El coche está acelerando");
    }

    public void frenar() {
        System.out.println("El coche está parado");
    }
}
