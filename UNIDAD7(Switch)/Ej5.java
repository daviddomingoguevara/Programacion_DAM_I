import java.util.Scanner;//Importamos la clase Scanner para leer datos por teclado
public class Ej5{//Vamos a crear un programa que  solicite una medida en ‘metros’ y a continuación solicite  qué unidad de medida se quiere convertir
                 
    public static void main(String[] args){
        double res;
        
        Scanner scan = new Scanner(System.in);//Creo el objeto Scanner

        System.out.println("Introduce la medida en metros");
        int metros = scan.nextInt();//Utilizamos int para introducir un numero entero

        scan.nextLine();
        System.out.println("Introduce la medida a la que se desea convertir(km, cm, mm): ");
        String medida = scan.nextLine();//Utilizamos String para introducir una cadena de texto

        switch(medida){
            case "km"://Para km, la medida introducida deberá ser dividida entre 1000
                res = metros/1000.0;
                System.out.println("La medida pasada a km es: "+res);
                break;
            case "cm"://Para cm, se deberá multiplicar por 100
                res = metros*100.0;
                System.out.println("La medida pasada a cm es: "+res);
                break;
            case "mm"://Para mm, se deberá multiplicar por 1000
                res = metros*1000.0;
                System.out.println("La medida pasada a mm es: "+res);
                break;          
            default://La medida introducida no es correcta, por lo tanto el programa muesta error
                System.out.println("La medida introducida no es correcta");
                break;


        }
        scan.close();//Cerramos el objeto Scanner
    }
}