public class AppEj4 {
    public static void main(String[] args) {
        Operacion suma = new Suma();
        Operacion mult = new Multiplicacion();
        System.out.println("Suma 5 + 3 = " + suma.calcular(5, 3));
        System.out.println("Multiplicación 5 * 3 = " + mult.calcular(5, 3));
    }
}