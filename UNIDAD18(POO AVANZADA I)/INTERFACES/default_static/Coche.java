public class Coche implements IVehiculo {
    String marca;
    int anyoFab; 
    String modelo;
    String estado;

    public Coche(int anyoFab, String estado, String marca, String modelo) {
        this.anyoFab = anyoFab;
        this.estado = estado;
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public void acelerar() {
        // TODO Auto-generated method stub
        System.out.println("El coche está acelerando...");
    }


    
}
