

public class Vehiculo {
    @Override
    public String toString() {
        return "Vehiculo [marca=" + marca + ", modelo=" + modelo + "]";
    }

    protected String marca;
    protected String modelo; 

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void acelerar(){
        System.out.println("El vehículo está acelerando.");
    }

    public void arrancar(){
        System.out.println("El vehículo está arrancando.");
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }


    


    
    
}
