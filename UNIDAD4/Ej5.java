public class Ej5{//Escribe un programa que tome un carácter (por ejemplo, 'A') y lo convierta a su valor numérico ASCII mediante casting. Luego, convierte ese valor numérico nuevamente al carácter correspondiente.
    public static void main(String[] args) {
        char caracter = 'A'; // Carácter inicial
        int numero = 65;

        // Conversión de carácter a su valor numérico ASCII
        int valorAscii = (int) caracter; 

        // Mostrar el valor numérico ASCII
        System.out.println("El valor ASCII del carácter '" + caracter + "' es: " + valorAscii);

        // Conversión del valor numérico ASCII de vuelta a carácter
        char caracterConvertido = (char) valorAscii; 

        // Mostrar el carácter convertido
        System.out.println("El carácter correspondiente al valor ASCII " + valorAscii + " es: '" + caracterConvertido + "'");
    }
}