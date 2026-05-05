class Animal{
    public void hacerSonido(){
        System.out.println("Sonido genérico");

    }
}

class Perro extends Animal{
    public void hacerSonido(){
        System.out.println("Guau");
    }
    public void moverCola(){
        System.out.println("El perro mueve la cola");
    }
}