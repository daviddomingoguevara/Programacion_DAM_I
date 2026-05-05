public class Calculadora implements IConversor{
    String version;

    public Calculadora(String version) {
        this.version = version;
    }

    @Override
    public void mostrarInfo() {
        // TODO Auto-generated method stub
        System.out.println("Sobreescribiendo el mostrar info de Iconversor");
    }
    

}
