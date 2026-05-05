public class AppInstrumento {
    public static void main(String[] args) {
        Instrumento i = crearInstrumento();
        i.tocar();
        i.afinar();
    }
    public static Instrumento crearInstrumento() {
        return new Guitarra();
    }

}
