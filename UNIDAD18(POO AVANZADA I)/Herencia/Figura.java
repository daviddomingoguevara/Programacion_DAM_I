class Figura {
    public void dibujar() {
        System.out.println("Dibujando figura");
    }
}

class Circulo extends Figura {
    @Override
    public void dibujar() {
        System.out.println("Dibujando círculo");
    }

    public void dibujar(String color) {
        System.out.println("Dibujando círculo de color " + color);
    }
}
