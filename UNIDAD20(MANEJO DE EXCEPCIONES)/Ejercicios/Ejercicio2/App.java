package Ejercicio2;

public class App {

    public static void main(String[] args) {

        CuentaBancaria c1 = new CuentaBancaria(200);

        try {
            c1.retirar(400);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(c1);
    }
}