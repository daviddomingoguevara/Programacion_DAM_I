public class App {
    public static void main(String[] args) {
        Universidad uni = new Universidad("Universidad Nacional", 3);

        Estudiante e1 = new Estudiante("Ana", 20, "A001");
        Estudiante e2 = new Estudiante("Luis", 22, "A002");
        Estudiante e3 = new Estudiante("María", 19, "A003");

        uni.registrarEstudiante(e1);
        uni.registrarEstudiante(e2);
        uni.registrarEstudiante(e3);

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        System.out.println(uni);
    }

    
}
