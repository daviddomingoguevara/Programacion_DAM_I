public class Ej2ok {
    public static void main(String[] args) {
        // Recorre las tablas del 1 al 10
        for (int i = 1; i <= 10; i++) {
            System.out.println("Tabla del " + i + ":");
            
            // Imprime los productos del 1 al 10
            for (int num = 1; num <= 10; num++) {
                System.out.println(i + " x " + num + " = " + (i * num));
            }
            
            System.out.println(); // Línea en blanco entre tablas
        }
    }
}
