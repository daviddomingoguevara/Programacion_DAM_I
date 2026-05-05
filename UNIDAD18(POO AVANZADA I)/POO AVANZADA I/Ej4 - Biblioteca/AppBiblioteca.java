public class AppBiblioteca {
    public static void main(String[] args) {

        Biblioteca biblio = new Biblioteca("Alejandría", 10000);

        Libro l1 = new Libro("Los 3 cerditos", "Raul", 1971);
        Libro l2 = new Libro("Los 7 enanitos", "David", 1971);
        Libro l3 = new Libro("hoal", "Pablo", 1999);

        biblio.registrarLibro(l1);
        biblio.registrarLibro(l2);
        biblio.registrarLibro(l3);

        System.out.println(l1);

    }

}
