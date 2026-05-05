public class Ej8{//Crea un programa que multiplique un número int y un double, mostrando cómo el int se convierte implícitamente a double durante la operación.
    public static void main(String[] args){
        int numInt = 3;//numero entero
        double numDouble = 7.8;///numero decimal
        double resultado = numInt * numDouble;
        System.out.println("El resultado de multiplicar " + numInt + " y " + numDouble + " es: " + resultado);/*Al realizar la multiplicación,
        el "int" se convierte explícitamente a "double" para que la operación sea válida y el resultado se muestre como decimal*/

    }
}