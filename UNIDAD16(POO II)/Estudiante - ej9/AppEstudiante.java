public class AppEstudiante {
    public static void main(String[] args) {
        Estudiante est1 = new Estudiante("David", 8.0, 6.0, 7.0);
        
        System.out.println("El promedio de las notas de "+est1.getNombre()+" es : "+est1.promedioNotas());

        //actulizar la nota 1 a 7
        est1.setNota1(-7);//como eds nota negativa , deberá salir que la  nota introducida es incorrecta
        System.out.println("El promedio de las notas de "+est1.getNombre()+" es : "+est1.promedioNotas());


    }   
    
}
