import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a crear un programa conversor de medidas");
        final double pulgada = 39.3701;
        final double pie = 3.28084;
        //Las declaro como final porque son c0onstantes, es decir su valor no va(puede) a cambiar
        
        mostrarMenu();

        int opcion = sc.nextInt();//introducimos la opcion deseada

        while(opcion!=1||opcion!=2||opcion!=3){

            if(opcion==1||opcion==2){
                System.out.println("Introduce el valor de la medida a convertir en metros: ");
                int medida = sc.nextInt();
                boolean valido = validaEntrada(medida);//innvocamos a la funcion booleana
                if(valido){
                    
                    if(opcion==1){//para esta opción convertimos a pulgadas
                        double resultado= conversor(medida, pulgada);
                        System.out.println(medida+" metros pasado a pulgadas es igual a: "+resultado+" pulgadas");
                        System.out.println("");//linea en blanco para diferenciar entre `categorías'
                        mostrarMenu();//tras haber convertido el dinero volvemos al inicio invocando el menú de nuevo

                    } else{//Aquí convertimos a pies
                        //pongo else porque no hay más opciones, es la 2 obligatoriamente
                        double resultado= conversor(medida, pie);
                        System.out.println(medida+" metros pasado a pies es igual a: "+resultado+" pies");
                        System.out.println("");//linea en blanco para diferenciar entre `categorías'
                        mostrarMenu();//vuelve al menú

                    }
                } else{
                    System.out.println("La validación es incorrecta, Se mostrará el menú de nuevo.");
                    System.out.println("");
                    mostrarMenu();
                }

            } else if(opcion==3){
                System.out.println("El usuario ha seleccionado la opcion 'salir'");
                System.out.println("Programa finalizado");
                sc.close();
                break;//a traves del break salimos del bucle y el programa acaba

            } else {
                System.out.println("Error, opciones válidas : 1, 2 o 3");

            }
            
            opcion = sc.nextInt();//volvemos a dar opcion de que ponga un dato válido 
        }
        
    }

    public static void mostrarMenu(){
        System.out.println("Elige que a que medida desea converir: ");
        System.out.println("1. Convertir a pulgadas");
        System.out.println("2. Convertir a pies");
        System.out.println("3.SALIR");
        
        //volvemos para  que el usuario introduzca una opcion de las proporcionadas          


    }

    public static double conversor(double medida, double opcion){
            double conversion = medida*opcion;
            return conversion;      

    }

    public static boolean validaEntrada(int introducido){
        boolean validacion = false;
        if (introducido>0&&introducido<=30000){
            validacion = true;
            return validacion;
        }
        return validacion;


    }
    
}
