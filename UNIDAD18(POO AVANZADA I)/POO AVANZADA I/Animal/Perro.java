public class Perro extends Animal {
    private int edad;

    // el constructor de Perro reciber los 3 atributos, 2 que hereda
    // de Animal y el específico de Perro
    public Perro(int edad, String raza, double peso) {
        super(raza, peso);// se invoca al constructor del padre (superClase)
        this.edad = edad;// atributo especial
    }

    @Override
    public void emitirSonido() {
        System.out.println("GUAU GUAU");
    }

    @Override
    public String toString() {
        return "Perro [edad=" + edad + ", raza= " + raza + ", peso= " + peso;
    }

}
