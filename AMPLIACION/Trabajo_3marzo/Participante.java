public interface Participante {
    // Método abstracto
    public abstract void iniciarParticipante();

    
    // Método por defecto, método que tiene implementación
    default void finalizarJuego() {
        System.out.println("Juego finalizado");
    }
}