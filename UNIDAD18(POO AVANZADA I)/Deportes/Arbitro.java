public interface Arbitro {

    // Método abstracto que las clases deben implementar obligatoriamente
    public abstract void validarReglas();

    // Método por defecto. Tiene código
    default void sancionar() {
        System.out.println("El árbitro puede sancionar faltas.");
    }

    // Método estático: pertenece a la interfaz y no hace falta crear un objeto para usarlo
    static void descripcion() {
        System.out.println("El árbitro es la máxima autoridad del juego.");
    }
}
