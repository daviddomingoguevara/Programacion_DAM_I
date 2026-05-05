import java.util.Scanner;

public class Ej1{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a crear un programa para introducir las horas:  ");

        System.out.println("Introduce las horas del instante 1: ");
        int h1 = sc.nextInt();

        System.out.println("Introduce los minutos del instante 1: ");
        int min1 = sc.nextInt();

        System.out.println("Introduce las horas del instante 2: ");
        int h2 = sc.nextInt();

        System.out.println("Introduce los minutos del instante 2: ");
        int min2 = sc.nextInt();
        sc.close();

        //llamamos a la funcion diferencia
        int resultado = diferenciaMin(h1, min1, h2, min2);
        System.out.println("La diferencia de minutos es: "+resultado);

    
    }

    public static int diferenciaMin(int hora1, int minuto1, int hora2, int minuto2){
        if ((hora1*60+minuto1)>(hora2*60+minuto2)){
            int resta = (hora1*60+minuto1)-(hora2*60+minuto2);
            return resta;
            


        } else {
            int resta = (hora2*60+minuto2)-(hora1*60+minuto1);
            return resta;
        } 

        
        
    }

}