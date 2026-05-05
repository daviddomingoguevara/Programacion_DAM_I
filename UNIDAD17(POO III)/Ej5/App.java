public class App {
    public static void main(String[] args) {

        Vuelo vuelo1 = new Vuelo("IB123", "Madrid", "Roma", 100);
        Pasajero pasajero1 = new Pasajero("Laura Gómez", "PAS01");

        // Crear reserva usando SOLO códigos
        int asientos = 4;

        if (vuelo1.reservarAsientos(asientos)) {
            Reserva reserva1 = new Reserva(
                    vuelo1.getCodigo(),
                    pasajero1.getIdentificador(),
                    asientos
            );

            reserva1.mostrarDetalle();
        }

        vuelo1.mostrarInfo();
    }
}
