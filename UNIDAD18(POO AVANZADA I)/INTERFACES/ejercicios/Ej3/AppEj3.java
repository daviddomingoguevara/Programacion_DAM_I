public class AppEj3 {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = { new Coche(), new Bicicleta() };
        for (Vehiculo v : vehiculos) {
            v.mover();
        }
    }
}