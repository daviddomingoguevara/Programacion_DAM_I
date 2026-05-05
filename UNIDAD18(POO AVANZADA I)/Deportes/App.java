public class App {

    public static void main(String[] args) {

        // Se crea una clase anónima que implementa la interfaz Arbitro
        Arbitro JesusCorrencueros = new Arbitro() {

            @Override
            public void validarReglas() {
                System.out.println("El árbitro valida las reglas.");
            }
        };

        // Instanciamos diferentes tipos de deportes
        Deporte futbol = new Futbol("Liga Española", JesusCorrencueros);
        Deporte baloncesto = new Baloncesto( "NBA", JesusCorrencueros);
        Deporte natacion = new Natacion("100m Libres", 2);
        Deporte waterpolo = new Waterpolo("Liga Nacional", JesusCorrencueros, 60);
        Deporte ciclismo = new Ciclismo("Tour de Francia", 150);

        // Guardamos todos los deportes en un array para poder recorrerlos fácilmente
        Deporte[] deportes = {futbol, baloncesto, natacion, waterpolo, ciclismo};

        // Llamada a los métodos estáticos directamente desde la Interfaz
        Deporte.reglamentoGeneral();
        Arbitro.descripcion();

        System.out.println("---------------------");

        // Recorremos cada deporte aplicando polimorfismo
        for(Deporte d : deportes) {

            d.iniciarCompetencia();
            
            // Verificamos de qué tipo es el deporte y aplicamos un casting
            // INDIVIDUAL
            if(d instanceof DIndividual) {
                System.out.println(" Es un deporte individual.");
                DIndividual ind = (DIndividual) d;
                ind.registrarGanador("Jugador 1");
            }

            // COLECTIVO
            if(d instanceof DColectivo) {
                System.out.println(" Es un deporte colectivo.");
                DColectivo col = (DColectivo) d;
                col.registrarGanador("Equipo A");
            }

            // CON BALÓN
            if(d instanceof DConBalon) {
                System.out.println(" Es un deporte con balón.");
                DConBalon balon = (DConBalon) d;
                balon.usarBalon();
            }

            // CON VEHÍCULO
            if(d instanceof DConVehiculo) {
                System.out.println(" Es un deporte con vehículo.");
                DConVehiculo veh = (DConVehiculo) d;
                veh.usarVehiculo();
            }

            // ACUÁTICO
            if(d instanceof DAcuatico) {
                System.out.println(" Es un deporte acuático.");
                DAcuatico acu = (DAcuatico) d;
                acu.enAgua();
            }

            // RAQUETA
            if(d instanceof DConRaqueta) {
                System.out.println(" Es un deporte con raqueta.");
                DConRaqueta raq = (DConRaqueta) d;
                raq.usarRaqueta();
            }

            // Llamamos al método por defecto de la interfaz
            d.finalizarCompetencia();

            

            System.out.println("---------------------");
        }
    }
}