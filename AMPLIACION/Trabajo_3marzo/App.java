import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            try {
                // menu
                System.out.println("");
                System.out.println("----- MENÚ PRINCIPAL -----");
                System.out.println("1. Elegir personaje y ver sus eventos");
                System.out.println("2. Salir");
                System.out.print("Selecciona una opción: ");

                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        ejecutarEventos(sc);
                        break;

                    case 2:
                        System.out.println("Programa finalizado.");
                        break;
                    default:
                        System.out.println("Error. Introduce una opción válida");
                        break;
                }

            } catch (InputMismatchException e) { // por si introduces un tipo de dato incorrecto (letras)
                System.out.println("Error: Debes introducir un número.");
                sc.nextLine();
            }

        } while (opcion != 2);

        sc.close();
    }

    public static void ejecutarEventos(Scanner sc) {

        Personaje[] personajes = new Personaje[4];
        Evento[] eventos = new Evento[4];

        // polimorfismo para crear los personajes
        personajes[0] = new Kapo("Kapo", 14);
        personajes[1] = new Heroe("Dominguero", 17);
        personajes[2] = new Asesino("Agente 69", 18);
        personajes[3] = new Valkiria("Benicia", 15);

        // polimorfismo para crear los eventos
        eventos[0] = new PVP("Combate aeréo", LocalDateTime.now().plusDays(20).plusMonths(3),
                LocalDateTime.of(2026, 7, 25, 18, 30), personajes[0]);

        eventos[1] = new Raid("Jefe final: KRATOS", LocalDateTime.of(2026, 1, 15, 6, 30),
                LocalDateTime.of(2026, 6, 20, 22, 30), personajes[1]);

        eventos[2] = new DesafioDiario("Desafio Diario 10 de marzo", LocalDateTime.of(2026, 2, 11, 12, 30),
                LocalDateTime.of(2026, 8, 10, 23, 30), personajes[2]);

        eventos[3] = new Raid("Oleadas de esqueletos", LocalDateTime.of(2026, 1, 15, 6, 30),
                LocalDateTime.of(2026, 5, 12, 3, 5), personajes[3]);

        int seleccion = -1;
        boolean seleccionValida = false;

        do {
            try {
                System.out.println("");
                System.out.println("--- ELIGE TU PERSONAJE ---");
                for (int i = 0; i < personajes.length; i++) {
                    System.out.println((i + 1) + ". " + personajes[i].getNombre());
                }
                System.out.print("Introduce el número de tu elección: ");

                seleccion = sc.nextInt();

                if (seleccion >= 1 && seleccion <= personajes.length) {
                    seleccionValida = true;
                } else {
                    System.out.println("Error: Elige un número entre 1 y " + personajes.length);
                }
            } catch (InputMismatchException e) { //por si introduces un tipo de dato incorrecto (letras)
                System.out.println("Error: Debes introducir un número.");
                sc.nextLine();
            }
        } while (!seleccionValida);

        Personaje personajeElegido = personajes[seleccion - 1];
        System.out.println("Has elegido a: " + personajeElegido.getNombre());

        for (Evento e : eventos) { 

           

            e.reglamentoGeneral();
            System.out.println("----------------------");
            // utilizamos instance of para identificar de qué tipo específico es cada objeto Evento dentro de tu lista
            if (e instanceof PVP) {
                System.out.println("Es un PVP.");
                PVP p = (PVP) e;
                p.personajeSeleccionado(e.getPersonaje()); // polimorfismo entre pvp y evento


                e.getPersonaje().habilidadEspecial(); //polimorfismo entre evento y personaje
                System.out.println("El evento " + p.getNombre() + " está activo: " + p.estaActivo());
                // bucle para ver si está un evento activo
                if (p.estaActivo()) {
                    p.otorgarRecompensa(e.getPersonaje());
                } else {
                    System.out.println("No se pueden recibir recompensas ni iniciar el evento. El evento está desactivado.");
                }
                System.out.println("---------------------------------------");
            }
            // utilizamos instance of para identificar de qué tipo específico es cada objeto Evento dentro de tu lista
            if (e instanceof Raid) {
                System.out.println("Es una Raid.");
                Raid r = (Raid) e;
                r.personajeSeleccionado(e.getPersonaje());

                e.getPersonaje().habilidadEspecial();
                System.out.println("El " + r.getNombre() + " está activo: " + r.estaActivo());

                if (r.estaActivo()) {
                    r.iniciarParticipante();
                    r.finalizarJuego();
                } else {
                    System.out.println("No se pueden iniciar el evento ni recibir recompensas. El evento está desactivado.");
                }
                System.out.println("---------------------------------------");
            }
            // utilizamos instance of para identificar de qué tipo específico es cada objeto Evento dentro de tu lista
            if (e instanceof DesafioDiario) {
                System.out.println("Es un Desafio Diario.");
                DesafioDiario Dd = (DesafioDiario) e;
                Dd.personajeSeleccionado(e.getPersonaje());

                e.getPersonaje().habilidadEspecial();
                System.out.println("El " + Dd.getNombre() + " está activo: " + Dd.estaActivo());

                if (Dd.estaActivo()) {
                    Dd.otorgarRecompensa(e.getPersonaje());
                } else {
                    System.out.println("No se pueden recibir recompensas ni iniciar el evento. El evento está desactivado.");
                }
                System.out.println("---------------------------------------");
            }
        }
    }
}