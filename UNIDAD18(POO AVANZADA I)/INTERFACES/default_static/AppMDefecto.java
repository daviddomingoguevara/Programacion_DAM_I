public class AppMDefecto {
    public static void main(String[] args) {
        Coche coche1 = new Coche(2010, "Usado", "Audi", "A3");

        //acelerar: metodo abstracto en la interfaz -> la clase (Coche)
        //tiene la obligacion de implementarlo
        coche1.acelerar();

        //el método frenar está implementado en la Interfaz
        //no es necesarioa seobreescribirlo en Coche
        //porque tiene implementación por defecto
        coche1.frenar();

        IConversor.KmAMillas(200);

        Calculadora calc = new Calculadora("V.01");
        calc.mostrarInfo();
    }
}
