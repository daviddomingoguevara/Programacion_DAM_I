public interface IConversor {
    static double KmAMillas(double km) {
        return km * 0.621371;
    }

    static double MillasaKm(double millas) {
        return millas / 0.621371;
    }

    default void mostrarInfo(){
        System.out.println("Conversor de unidades");
    }
}
