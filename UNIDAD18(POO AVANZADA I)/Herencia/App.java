public class App {
    
    public static void main(String[] args) {

        

        Empleado[] empleados = new Empleado[2];
        empleados[0]= new Empleado();
        empleados[1]= new Programador();

        Empleado e = new Programador();
        ((Programador)e).compilarCodigo();

        Empleado e2 = new Programador();
        ((Programador)e2).compilarCodigo();




        for (int i = 0; i < empleados.length; i++) {

            
            
        }



        
    }


    


    
    
}
