public interface Deporte {

    // Método abstracto
    public abstract void iniciarCompetencia();

    

    // Método estático
    static void reglamentoGeneral() {
        System.out.println("Todos los deportes deben respetar el juego limpio. Nada de celebraciones lesivas (Cabeza señores)");
    }

    // Método por defecto
    default void finalizarCompetencia() {
        System.out.println("Competencia finalizada.");
    }
}