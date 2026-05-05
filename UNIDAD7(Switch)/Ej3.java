import java.util.Scanner;//Importamos la clase Scanner para leer datos por teclado
public class Ej3{//Vamos a crear un programa que imprima el nombre del mes a parrtir de un numero del uno al 12
                 
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);//Creo el objeto Scanner
        System.out.println("Introduce el mes del año (del 1 al 12)");
        int mes = scan.nextInt();
        switch(mes) {
            case 1:
                System.out.println("Enero");
                break;
            case 2:
                System.out.println("Febrero");
                break;
            case 3:    
                System.out.println("Marzo");
                break;          
            case 4:
                System.out.println("Abril");
                break;                              
            case 5:
                System.out.println("Mayo");
                break;  
            case 6:
                System.out.println("Junio");
                break;
            case 7:
                System.out.println("Julio");          
                break;
            case 8:
                System.out.println("Agosto");
                break;
            case 9:
                System.out.println("Septiembre");
                break;
            case 10:
                System.out.println("Octubre");
                break;
            case 11:
                System.out.println("Noviembre");
                break;
            case 12:
                System.out.println("Diciembre");
                break;                
            default:
                System.out.println("Error, mes no valido");
                break;

            

        }
        scan.close();//Cerramos el objeto Scanner
    }
}