import java.util.Scanner;
public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a realizar un programa para contabilizar palabras: ");
        int a = 0;
        int m = 0;
        int n= 0;
        String nombre ="";//para que entre al bucle directamente



        while(!nombre.equalsIgnoreCase("salir")){
            System.out.println("Introduce palabaras: ");
            nombre = sc.nextLine();
            if(nombre.equalsIgnoreCase("salir")){
                
                break;
            }

            if (nombre.charAt(0) == 'a'){
                a++;
            }
            if (nombre.charAt(0) == 'm'){
                m++;
            }
            if (nombre.charAt(0) != 'a'&&nombre.charAt(0) != 'm'){
                n++;
            }

        }

        System.out.println("Programa finalizado");
        System.out.println("El numero de palabras que empiezan por a es:"+a);
        System.out.println("El numero de palabras que empiezan por m es:"+m);
        System.out.println("El numero de palabras que no empiezan por a ni por m es:"+n);

    }

}