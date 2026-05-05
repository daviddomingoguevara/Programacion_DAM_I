import java.util.Scanner;//Importamos la clase Scanner para leer la entrada del usuario
public class Ej11 {
    public static void main(String[] args) {
        
        String c1,c2,c3;//bibloteca, lluvia, tareas

        Scanner miescaner = new Scanner(System.in);//Creamos un objeto Scanner para leer la entrada del usuario

        System.out.println("Hay que ir a la bilioteca? ");//Solicitamos al usuario que ingrese un número entero positivo
        c1 = miescaner.nextLine();

        System.out.println("¿LLueve? ");//Solicitamos al usuario que ingrese un número entero positivo
        c2 = miescaner.nextLine();

        System.out.println("¿Has hecho las tareas? ");//Solicitamos al usuario que ingrese un número entero positivo
        c3 = miescaner.nextLine();

        //Introducimos si o por el contrario cualquier otra cosa para determinar true o false
        boolean irBiblioteca = c1.equalsIgnoreCase("si");
        boolean llueve = c2.equalsIgnoreCase("si");
        boolean hechoTareas = c3.equalsIgnoreCase("si");

        boolean resultado = irBiblioteca || (llueve && hechoTareas);
        System.out.println("¿Puedo salir? " + resultado);//Mostramos el resultado al usuario
       


        //cierra el escaner
        miescaner.close();
   
        }

    
}   