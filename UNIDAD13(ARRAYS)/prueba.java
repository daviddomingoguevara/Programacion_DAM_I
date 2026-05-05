import java.util.Scanner;

public class prueba{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //crear las variables de los arrays

        // variable para el array de enteros
        int [] numeros;

        //variable para el array de Strings
        String cadenas[];

        String cadenas2[]={"lunes", "martes", "miercoles"};

        //crear el array de enteros, de 4 posiciones
        numeros = new int[4];

        //crear el array de Strings, de 3posiciones
        cadenas = new String[3];

        /*

        numeros[0]= 1;
        numeros[1]= 2;
        numeros[2]= 3;
        numeros[3]= 4;
        numeros[4]= 5;*/
        //System.out.println("Introduce 4 numeros");

        /*for(int i =0; i<4; i++){
            numeros[i] = sc.nextInt();
            System.out.println(numeros[i]*2);
            

        }
        System.out.println("EL primer numero es: "+numeros[0]);*/

        System.out.println("Introduce 3 palabras");
         for(int i =0; i<3; i++){
            cadenas[i] = sc.nextLine();
            

        }



        for(int i =0; i<3; i++){
            System.out.println(cadenas[i].toUpperCase());
            

        }
        

        sc.close();
        
    }
} 