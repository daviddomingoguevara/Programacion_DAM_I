public class Inventario {
    // atributos
    private int cantidadAgua;// cantidad de Agua disponible
    private int cantidadLeche;// cantidad de Leche disponible
    private int cantidadCafe;// cantidad de Café disponible
    private int cantidadChocolate;// cantidad de Chocolate disponible
    private int cantidadTe;// cantidad de Té disponible
    private int cantidadAzucar;// cantidad de Azucar disponible
    private int cantidadVasos;// cantidad de Vasos disponibles
    private int cantidadCucharitas;// cantidad de Cucharitas disponibles

    // constructor
    public Inventario() {// optimizamos esta funcion para acortar codigo ya que ya hay dos funciones que
                         // llevan a cabo esta función
        recargarIngredientes();
        recargarUtensilios();
    }

    // Métodos de recarga
    public void recargarIngredientes() {
        this.cantidadAgua = 4000;
        this.cantidadCafe = 1000;
        this.cantidadLeche = 1000;
        this.cantidadChocolate = 1000;
        this.cantidadTe = 1000;
        this.cantidadAzucar = 1000;
    }

    public void recargarUtensilios() {
        this.cantidadVasos = 200;
        this.cantidadCucharitas = 200;
    }

    public void mostrarInventario() {
        System.out.println("\n--- ESTADO ACTUAL DEL INVENTARIO ---");
        System.out.println("Agua: " + cantidadAgua + " ml");
        System.out.println("Café: " + cantidadCafe + " g");
        System.out.println("Leche: " + cantidadLeche + " g");
        System.out.println("Chocolate: " + cantidadChocolate + " g");
        System.out.println("Té: " + cantidadTe + " g");
        System.out.println("Azúcar: " + cantidadAzucar + " g");
        System.out.println("Vasos: " + cantidadVasos + " uds");
        System.out.println("Cucharitas: " + cantidadCucharitas + " uds");
        System.out.println("------------------------------------");

    }

    public boolean hayStock(Bebida bebida, int gramosAzucar) {
        if (this.cantidadAgua < bebida.getReqAgua()) {
            System.out.println("Producto no disponible. Falta: AGUA");
            return false;
        }
        if (this.cantidadCafe < bebida.getReqCafe()) {
            System.out.println("Producto no disponible. Falta: CAFÉ");
            return false;
        }
        if (this.cantidadLeche < bebida.getReqLeche()) {
            System.out.println("Producto no disponible. Falta: LECHE");
            return false;
        }
        if (this.cantidadChocolate < bebida.getReqChocolate()) {
            System.out.println("Producto no disponible. Falta: CHOCOLATE");
            return false;
        }
        if (this.cantidadTe < bebida.getReqTe()) {
            System.out.println("Producto no disponible. Falta: TÉ");
            return false;
        }
        if (this.cantidadAzucar < gramosAzucar) {
            System.out.println("Falta: AZÚCAR");
            return false;
        }

        if (this.cantidadVasos < 1) {
            System.out.println("Falta: VASOS");
            return false;
        }
        if (this.cantidadCucharitas < 1) {
            System.out.println("Falta: CUCHARITAS");
            return false;
        }

        return true;
    }

    public void consumir(Bebida bebida, int gramosAzucar) {
        this.cantidadAgua -= bebida.getReqAgua();
        this.cantidadCafe -= bebida.getReqCafe();
        this.cantidadLeche -= bebida.getReqLeche();
        this.cantidadChocolate -= bebida.getReqChocolate();
        this.cantidadTe -= bebida.getReqTe();
        this.cantidadAzucar -= gramosAzucar;
        this.cantidadCucharitas--;
        this.cantidadVasos--;
    }

    // getters
    public int getAgua() {
        return cantidadAgua;
    }

    public int getCafe() {
        return cantidadCafe;
    }

    public int getLeche() {
        return cantidadLeche;
    }

    public int getChocolate() {
        return cantidadChocolate;
    }

    public int getTe() {
        return cantidadTe;
    }

    public int getAzucar() {
        return cantidadAzucar;
    }

    public int getVasos() {
        return cantidadVasos;
    }

    public int getCucharitas() {
        return cantidadCucharitas;
    }

}
