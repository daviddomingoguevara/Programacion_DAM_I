public class Rectangulo {
    //ATRIBUTOD
    double ancho;
    double alto;

    //Constructor
    public Rectangulo(int ancho, int alto){
        this.ancho=ancho;
        this.alto=alto;
    }

    //METODOS
    public double calcularPerimetro(){
        return  (2*ancho)+(2*alto);
    }
    
    public double calcularArea(){
        return ancho*alto;
    }
}
