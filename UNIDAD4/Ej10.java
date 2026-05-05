public class Ej10{//Escribe un programa que tome un número de tipo short y lo convierta explícitamente a int. Luego, realiza la conversión inversa (de int a short) y muestra ambos valores.
    public static void main(String[] args){
        short numeroShort = 70; //Número short
        int numeroInt = (short) numeroShort; // Conversión explícita de short a int

        // Mostrar ambos valores por pantalla
        System.out.println("El número short es: " + numeroShort);
        System.out.println("El número convertido a int es: " + numeroInt);

        // Conversión inversa de int a short
        short numeroShortConvertido = (int) numeroInt; // Conversión explícita de int a short

        // Mostrar el valor convertido por pantalla
        System.out.println("El número convertido de nuevo a short es: " + numeroShortConvertido);
        
    }

}