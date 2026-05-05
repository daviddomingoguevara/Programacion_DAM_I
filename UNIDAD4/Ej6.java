public class Ej6{//Escribe un programa que reciba un número decimal float y lo convierta a byte usandocasting explícito. Muestra los valores originales y convertidos, destacando la posible pérdida de precisión.
    public static void main(String[] args) {
        float numeroFloat = 130.5f; //Número float. Este numero es mayor que el rango de byte(que solo llega hasta 128 por lo que habrá pérdida de precisión)
        
        // Conversión explícita de float a byte
        byte numeroByte = (byte) numeroFloat; 
        float resultado;
        
        // Mostrar ambos valores por pantalla
        System.out.println("El número float es: " + numeroFloat);//Muestro el número original
        System.out.println("El número convertido a byte es: " + numeroByte);//Muestro el número convertido

        resultado = numeroByte>0?(numeroFloat - numeroByte):(numeroFloat -(numeroByte*-1));//Si el byte es positivo resto normalmente, si es negativo lo convierto a positivo y resto
        System.out.println("La pérdida de precisión es: " + resultado);//Muestro la pérdida de precisión

        
        
        
        
    }
}