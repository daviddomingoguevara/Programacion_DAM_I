public class AppBiblioteca {
    public static void main(String[] args) {
        Autor a1 = new Autor("Pepe", "pepe@gmail.com", null);
        Libro l1 = new Libro("LOS 7 ENANITOS", false, 0);

        a1.contadorLibros();
        a1.mostrarInformacion();

    }
    
}
