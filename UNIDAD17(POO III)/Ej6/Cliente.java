public class Cliente {

    private String nombre;
    private String identificador;
    private int mesaAsignada;

    public Cliente(String nombre, String identificador) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.mesaAsignada = 0;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getMesaAsignada() {
        return mesaAsignada;
    }

    
    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre);
        System.out.println("ID: " + identificador);
        if (mesaAsignada == 0) {
            System.out.println("Mesa asignada: ninguna");
        } else {
            System.out.println("Mesa asignada: " + mesaAsignada);
        }
    }
}

