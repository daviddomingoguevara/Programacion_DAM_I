public class App {
    public static void main(String[] args) {

        Mesa mesa1 = new Mesa(1, 4);
        Cliente cliente1 = new Cliente("Luis", "CL10");
        Plato plato1 = new Plato("Paella", 12.50);

        cliente1.mostrarDatos();//información del cliente 
        mesa1.mostrarDatos();//información de la mesa 
        plato1.mostrarDatos();//información del plato

        
        
        

    }
}