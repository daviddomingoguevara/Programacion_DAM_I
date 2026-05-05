public class ReproductorMP3 implements Reproducible, Cargable{
    String marca;
    double precio;

    public ReproductorMP3(String marca, double precio) {
        this.marca = marca;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "ReproductorMP3 [marca=" + marca + ", precio=" + precio + "]";
    }

    //métodos de la interfz Reproducible
    @Override
    public void detener() {
        // TODO Auto-generated method stub
        System.out.println("Deteniendo...");
    }

    @Override
    public void pausar() {
        // TODO Auto-generated method stub
        System.out.println("Pausando...");
        
    }

    @Override
    public void reproducir() {
        // TODO Auto-generated method stub
        System.out.println("Reproduciendo...");
        


    }

    //método de la interfaz Cargable
    @Override
    public void cargar() {
        // TODO Auto-generated method stub
        System.out.println("Carga realizada");
        
    }

    
    
    
}
