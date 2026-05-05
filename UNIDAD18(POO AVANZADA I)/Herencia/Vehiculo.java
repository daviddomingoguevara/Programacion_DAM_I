public class Vehiculo {
    public void arrancar(){
        System.out.println("Vehiculo arrancando");
    }
}

class Coche extends Vehiculo{
    public void arrancar(){
        System.out.println("Coche arrancando");
    }
    public void abrirMaletero(){
        System.out.println("Maletero abierto");
    }
}
