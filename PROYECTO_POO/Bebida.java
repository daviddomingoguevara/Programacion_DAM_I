public class Bebida {
    //atributos
    private String nombre;
    private double precio;//Precio de la bebida
    private int reqCafe;//cantidad de cafe requerida
    private int reqAgua;//cantidad de Agua requerida
    private int reqLeche;//cantidad de Leche requerida
    private int reqChocolate;//cantidad de Chocolate requerida
    private int reqTe;//cantidad de Té requerida

    //constructor
    public Bebida(String nombre, double precio, int reqCafe, int reqAgua, int reqLeche, int reqChocolate, int reqTe) {
        this.nombre = nombre;
        this.precio = precio;
        this.reqCafe=reqCafe;
        this.reqAgua=reqAgua;
        this.reqLeche=reqLeche;
        this.reqChocolate = reqChocolate;
        this.reqTe=reqTe;
    }

    //Getters
    public String getNombre(){
        return nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public int getReqCafe(){
        return reqCafe;
    }

    public int getReqAgua(){
        return reqAgua;
    }

    public int getReqLeche(){
        return  reqLeche;
    }

    public int getReqChocolate(){
        return reqChocolate;
    }

    public int getReqTe(){
        return reqTe;
    }


}