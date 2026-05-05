
public class Ej3 {
    public static void main(String[] args) {
        int[]enteros = new int[10];
        
        int suma = 0;

         System.out.println("Números generados: ");

        // Rellenar el array con valores aleatorios entre 1 y 100
        for (int i = 0; i < enteros.length; i++) {
            
            enteros[i] = (int)(Math.random() * 101);
            suma += enteros[i];                // Acumular la suma
            System.out.println(enteros[i]);
        }

        

        // Mostrar la suma final
        System.out.println("Suma total: " + suma);

    }
    
}
