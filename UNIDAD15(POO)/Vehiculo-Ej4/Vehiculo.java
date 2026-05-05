public class Vehiculo{
    //ATRIBUTOS
    String tipo;
    int numRuedas;
    String estado;//Nuevo o usado

    
    //CONSTRUCTOR
    public Vehiculo(String tipo, int numRuedas, String estado){
        this.tipo = tipo;
        this.numRuedas=numRuedas;
        this.estado=estado;
    }
    
    //metodos
    public void mostrarDetalle(){
        int contador = 8;
        System.out.println("El tipo de coche es un: "+tipo+", tiene "+numRuedas+" ruedas y está "+estado);
        for(int i=0;i<2;i++){
            System.out.println(i);
            System.out.println(contador);
        }
    }
    

}