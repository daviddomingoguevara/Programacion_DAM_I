public class AppOrdenador {
    public static void main(String[] args) {
        Ordenador o1 = new Ordenador(4);

        o1.addComponente("chip", "Asus", 200);
        o1.addComponente("RAM", "nvidia", 4000);
        o1.addComponente("procesador", "ryzen", 2000);
        o1.addComponente("tarjeta gráfica", "nvidida", 250);

        System.out.println(o1);

        
        

    }
}
