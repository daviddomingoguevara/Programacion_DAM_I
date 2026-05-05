public class AppInterfaces {
    public static void main(String[] args) {
        ReproductorMP3 mimp3 = new ReproductorMP3("Apple", 200);

        mimp3.cargar();//de la interfaz cargable
        mimp3.reproducir();//de la interfaz reproducible
        mimp3.detener();
    }
}
