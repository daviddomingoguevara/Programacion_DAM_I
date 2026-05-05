
import java.util.Scanner;

public class App {

    private Inventario inventario;// al crear el inventario se rellenan al máximo las cantidades
    static private Bebida[] listaBebidas;
    private double recaudacionTotal;

    public App() {

        this.inventario = new Inventario();
        this.recaudacionTotal = 0.0;// inicializacion de la varible de recaudacion

        // Array con las diferentes bebidas
        listaBebidas = new Bebida[5];
        listaBebidas[0] = new Bebida("Café Expreso", 1.0, 7, 35, 0, 0, 0);
        listaBebidas[1] = new Bebida("Café Largo", 1.2, 10, 50, 0, 0, 0);
        listaBebidas[2] = new Bebida("Café con Leche", 1.5, 8, 100, 12, 0, 0);
        listaBebidas[3] = new Bebida("Té", 1.1, 0, 120, 0, 0, 10);
        listaBebidas[4] = new Bebida("Chocolate", 1.5, 0, 150, 0, 25, 0);
    }

    public static void main(String[] args) {
        int opcion = 0;
        int seleccionBebida = 0;
        int seleccionAzucar = 0;

        App app = new App();

        Scanner sc = new Scanner(System.in);

        do {

            app.mostrarMenu();// menu principal

            opcion = app.validarMenu(sc, opcion);

            switch (opcion) {
                case 1:
                    app.menuBebidas();// llama al menu de bebidas

                    seleccionBebida = app.validarBebida(sc, seleccionBebida);

                    Bebida bebida = listaBebidas[seleccionBebida - 1];// tras la seleccion se asigna la bebida
                                                                      // correspondiente

                    app.menuAzucar();// menu del azucar ( sin azucar, dulce, muy dulce)

                    seleccionAzucar = app.validarAzucar(sc, seleccionAzucar);

                    // Inicializamos los gramos de azucar
                    int gramosAzucar = 0;
                    switch (seleccionAzucar) {// utilizamos este switch para conventir la seleccion de azucar a gramos
                        case 1:
                            gramosAzucar = 0;
                            break;
                        case 2:
                            gramosAzucar = 3;
                            break;
                        case 3:
                            gramosAzucar = 6;
                            break;
                    }

                    if (app.inventario.hayStock(bebida, gramosAzucar)) {
                        app.inventario.consumir(bebida, gramosAzucar);
                        switch (gramosAzucar) {// Muestra un mensaje personalizado según la cantidad de azucar que lleve
                            case 0:
                                System.out.println("\nTu " + bebida.getNombre() + " sin azucar esta listo");
                                break;
                            case 3:
                                System.out.println("\nTu " + bebida.getNombre() + " dulce esta listo");
                                break;
                            case 6:
                                System.out.println("\nTu " + bebida.getNombre() + " muy dulce esta listo");
                                break;
                        }

                        app.recaudacionTotal += bebida.getPrecio();
                    }
                    break;
                case 2:
                    app.inventario.recargarIngredientes();
                    System.out.println("\nIngredientes recargados.");
                    break;
                case 3:
                    app.inventario.recargarUtensilios();
                    System.out.println("\nVasos y cucharitas recargados.");
                    break;
                case 4:
                    app.inventario.mostrarInventario();
                    System.out.println("Recaudación actual: " + app.recaudacionTotal + "EUR");
                    System.out.println("------------------------------------");
                    break;
                case 5:
                    System.out.println("Saliendo da la maquina...");
                    break;
            }
        } while (opcion != 5);
    }

    // Menú de opciones
    public void mostrarMenu() {
        System.out.println("\n=== MENÚ DE OPCIONES ===");
        System.out.println("1. Seleccionar bebida");
        System.out.println("2. Recargar ingredientes");
        System.out.println("3. Recargar utensilios");
        System.out.println("4. Consultar depósito y stock");
        System.out.println("5. Salir");
        System.out.print("Selecciona una opción: ");
    }

    // Menú de bebidas
    public void menuBebidas() {

        System.out.println("\n=== Menú bebidas ===");

        for (int i = 0; i < listaBebidas.length; i++) {
            System.out.println((i + 1) + ". " + listaBebidas[i].getNombre());
        }

        System.out.print("Selecciona una bebida: ");

    }

    // Menú para seleccionar cantidad de azucar
    public void menuAzucar() {
        System.out.println("\n Selecciona la cantidad de azúcar");
        System.out.println("1. Sin azucar");
        System.out.println("2. Dulce");
        System.out.println("3. Muy dulce");
        System.out.print("Selección: ");
    }

    // Método que valida la opcion seleccionada recogida por el escaner
    public int validarMenu(Scanner sc, int opcion) {
        opcion = sc.nextInt();

        while (opcion < 1 || opcion > 5) {// si el cliente introduce un dato erróneo, lo vuelve a pedir
            System.out.println("\nOpción no válida");
            mostrarMenu();
            opcion = sc.nextInt();
        }
        return opcion;
    }

    // Método que valida la opcion de bebida recogida por el escaner
    public int validarBebida(Scanner sc, int seleccionBebida) {
        seleccionBebida = sc.nextInt();

        while (seleccionBebida < 1 || seleccionBebida > 5) {// si el cliente introduce un dato erróneo, lo vuelve a
                                                            // pedir
            System.out.println("\nOpción no válida, vuelva a seleccionar una opción.  ");
            menuBebidas();
            seleccionBebida = sc.nextInt();
        }
        return seleccionBebida;

    }

    // Método que recoge la opcion de azucar recogida por el escaner
    public int validarAzucar(Scanner sc, int seleccionAzucar) {
        seleccionAzucar = sc.nextInt();

        while (seleccionAzucar < 1 || seleccionAzucar > 3) {// si el cliente introduce un dato erróneo, lo vuelve a
                                                            // pedir
            System.out.println("\nOpción no válida, vuelva a seleccionar una opción.  ");
            menuAzucar();
            seleccionAzucar = sc.nextInt();
        }
        return seleccionAzucar;

    }

}
