
public class Animal {
    protected  String raza;
    protected  double peso;

    public Animal(String raza, double peso) {
        this.raza = raza;
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Datos  [raza=" + raza + ", peso=" + peso + "]";
    }

    public String getRaza() {
        return raza;
    }

    public double getPeso() {
        return peso;
    }

    public void emitirSonido(){
        System.out.println("El animal emite un sonido");
    }

}