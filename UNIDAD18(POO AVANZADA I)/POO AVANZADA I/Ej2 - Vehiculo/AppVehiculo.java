public class AppVehiculo {
    public static void main(String[] args) {
        Vehiculo v1 = new Vehiculo("Renault", "2010");
        v1.arrancar();
        v1.acelerar();
        System.out.println(v1);

        //Coche c1 = new Coche(4);
        //c1.acelerar();

        Moto m1 = new Moto(125, "Yamaha", "750R");
        m1.acelerar();
    }
}
