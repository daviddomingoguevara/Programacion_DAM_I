public class Reserva {

    private String codigoVuelo;
    private String idPasajero;
    private int asientosReservados;

    public Reserva(String codigoVuelo, String idPasajero, int asientosReservados) {
        this.codigoVuelo = codigoVuelo;
        this.idPasajero = idPasajero;
        this.asientosReservados = asientosReservados;
    }

    public void mostrarDetalle() {
        System.out.println("Detalle de la reserva:");
        System.out.println("Vuelo: " + codigoVuelo);
        System.out.println("Pasajero: " + idPasajero);
        System.out.println("Asientos reservados: " + asientosReservados);
    }
}
