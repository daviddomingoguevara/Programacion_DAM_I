class Instrumento {
    public void tocar() {
        System.out.println("Sonido genérico");
    }
}

class Guitarra extends Instrumento {
    public void tocar() {
        System.out.println("Rasgueando guitarra");
    }

    public void afinar() {
        System.out.println("Afinando guitarra");
    }
}
