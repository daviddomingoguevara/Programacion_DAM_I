import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena;
        System.out.println("Vamos a crear un programa que solicite cadenas de texto hasta que el usuario inttoduzca 'salir'");
        System.out.println("Introduce inicio para comenzar: ");
        cadena = sc.nextLine();
        while (!"salir".equals(cadena)) {
            System.out.println("Introduce cadenas de texto: ");
            cadena = sc.nextLine();
            int vocales = cuentaVocales(cadena);
            System.out.println("La cadena de texto introducida tiene " + vocales + " vocales");
        }
        System.out.println("Programa finalizado.");
        //System.out.println("La cadena de texto introducida tiene vocales");
        sc.close();
    }

    public static int cuentaVocales(String prueba) {
        int cuenta = 0;
        int longitud = (prueba.length());
        for (int i = 0 ; i < longitud; i++) {
            if (prueba.charAt(i) == 'a' || prueba.charAt(i) == 'e' || prueba.charAt(i) == 'i' || prueba.charAt(i) == 'o'|| prueba.charAt(i) == 'u') {
                cuenta++;
                

            }
        }
        return cuenta;

    }
}