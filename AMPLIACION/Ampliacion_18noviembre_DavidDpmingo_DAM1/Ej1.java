import java.util.Scanner;//librería para importar el escáenr después

public class Ej1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¡Hola!, vamos a crear un programa para hacer conversiones de divsas");
        
        //declaramos el valor de las monedas
        //utilizaremos el atributo 'final' porque son constantes quen no cambian su valor
        final double  usd = 1.0479; //double porque el valor es decimal
        final double  cad = 1.4934; 

        mostrarMenu();

        int seleccion = sc.nextInt();//introducimos la opcion deseada

        while(seleccion!=1||seleccion!=2||seleccion!=3){

            if(seleccion==1||seleccion==2){
                System.out.println("Introduce el valor del dinero a convertir: ");
                int dinero = sc.nextInt();
                boolean valido = validaEntrada(dinero);
                if(valido){
                    if(seleccion==1){//para esta opción convertimos a usd
                        double valorConvertido = dinero*usd;
                        System.out.println("La cantidad de "+dinero+" euros en Dolares es: "+valorConvertido);
                        System.out.println("");//linea en blanco para diferenciar entre `categorías'
                        mostrarMenu();//tras haber convertido el dinero volvemos al inicio invocando el menú de nuevo

                    } else{//para esta (nº2) convertimos a cad
                        double valorConvertido = dinero*cad;
                        System.out.println("La cantidad de "+dinero+" euros en Dolares canadienses es: "+valorConvertido);
                        System.out.println("");
                        mostrarMenu();

                    }
                } else{
                    System.out.println("La validación es incorrecta, de vuelta al menú");
                    System.out.println("");
                    mostrarMenu();
                }

            } else if(seleccion==3){
                System.out.println("El usuario ha seleccionado la opcion 'salir'");
                System.out.println("programa finalizado");
                sc.close();
                break;//a traves del break salimos del bucle y el programa acaba

            } else {
                System.out.println("Error, opciones válidas : 1, 2 o 3");

            }
            
            seleccion = sc.nextInt();//volvemos a dar opcion de que ponga un dato válido 
        }
        
    }

    public static void mostrarMenu(){
        System.out.println("Elige que servicio desea: ");
        System.out.println("1. Convertir a USD");
        System.out.println("2. Convertir a CAD");
        System.out.println("3.SALIR");
        return;
        //volvemos para tener la opcion de que el usuario introduzca un valor               


    }

    public static boolean validaEntrada(int introducido){
        boolean correcto = false;
        if (introducido>0&&introducido<=10000){
            correcto = true;
            return correcto;
        }
        return correcto;


    }

    /*//añado esta funcion para que la funcion main sea mas ligera y mas entendible
    public static double  calculoValor(boolean valido, double dinero, int seleccion, double usd, double cad){
        if(valido){
                    if(seleccion==1){//para esta opción convertimos a usd
                        double valorConvertido = dinero*usd;
                        System.out.println("La cantidad de "+dinero+" euros en Dolares es: "+valorConvertido);
                        System.out.println("");
                        mostrarMenu();

                    } else{//para esta (nº2) convertimos a cad
                        double valorConvertido = dinero*cad;
                        System.out.println("La cantidad de "+dinero+" euros en Dolares canadienses es: "+valorConvertido);
                        System.out.println("");
                        mostrarMenu();

                    }
                } else{
                    System.out.println("La validación es incorrecta, de vuelta al menú");
                    System.out.println("");
                    mostrarMenu();
                }
    }*/

}

