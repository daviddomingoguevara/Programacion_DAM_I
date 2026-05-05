// package Vehiculo;

public class AppVehiculo {
    public static void main(String[] args) {

        int cantidad = 100;

        Vehiculo veh1 = new Vehiculo("1457 GTF", "Renault", 0);
        Vendedor ven1 = new Vendedor("Pepe", "pepe@gmail.com", 200000);
        Vendedor ven2 = new Vendedor("Pablo", "pablo@gmail.com");
        Vehiculo veh2 = new Vehiculo("0987 LKJ", 0);

        veh1.mostrarInformacion();
        System.out.println("El email del vendedor 1 es: "+ven1.getEmail());

        veh2.registrarKm(cantidad);
        veh2.mostrarInformacion();

    }

}
