
public class Ej3 {//Crea un programa que sume un número entero (int) y un número flotante (float). Usa el casting implícito para que el entero se convierta automáticamente a float.
    public static void main(String[] args){
        int numeroEntero = 12; //Número entero
        float numeroFlotante = 5.6f; //Número flotante
   

        float suma = numeroEntero + numeroFlotante; //Suma con casting implícito

        System.out.println("La suma de " + numeroEntero + " y " + numeroFlotante + " es: " + suma); //Muestro el resultado

    }

}