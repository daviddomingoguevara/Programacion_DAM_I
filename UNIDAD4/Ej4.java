public class Ej4{//Crea un programa que tome un número long y lo convierta explícitamente a int.Asegúrate de manejar la pérdida de precisión si el número es demasiado grande.
    public static void main(String[] args) {
        long numeroLong = 2000000000L; //Número long. Este numero es mayor que el rango de int(que solo llega hasta 128 por lo que habrá pérdida de precisión)
        
        // Conversión explícita de long a int
        int numeroInt = (int) numeroLong; 
        long resultado;
        
        // Mostrar ambos valores por pantalla
        System.out.println("El número long es: " + numeroLong);
        System.out.println("El número convertido a int es: " + numeroInt);

        resultado = numeroInt>0?(numeroLong - numeroInt):(numeroLong -(numeroInt*-1));
        System.out.println("La pérdida de precisión es: " + resultado);

        
        
        
        
    }
}