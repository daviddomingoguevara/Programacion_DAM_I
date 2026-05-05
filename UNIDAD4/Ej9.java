public class Ej9{//Crea un programa que tome un número double y lo convierta explícitamente a long, observando el truncamiento de la parte decimal.
    public static void main(String[] args){
        /*Para este ejercicio nuestro objetivo es quitar la parte decimal, por ejemplo 7.42 = 7.00 */
        double numeroDouble = 5.47; //Número double con parte decimal
        long numeroLong = (long) numeroDouble; // Conversión explícita de double a long, truncando la parte decimal
                                                //Al hacer la conversión explícita de double a long, la parte decimal se pierde y solo queda la parte entera.

        // Mostrar ambos valores por pantalla
        System.out.println("El número double es: " + numeroDouble);
        System.out.println("El número convertido a long es: " + numeroLong); // La parte decimal se pierde
        
    }

}