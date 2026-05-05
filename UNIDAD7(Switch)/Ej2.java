import java.util.Scanner;//Importamos la clase Scanner para leer datos por teclado
public class Ej2{//Vamos a crear un programa que imprima nuestra nota a partir de una letra de la a la F
                 //En este A será la nota más alta, mientras que F será la más baja
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);//Creo el objeto Scanner
        System.out.println("Introduce tu calificacion (A,B,C;D,F)");
        String nota = scan.nextLine();//Utilizamos strting para leer letras
        switch(nota) {
            case "A"://Para la letra A, el programa imprimirá Sobresaliente
                System.out.println("Sobresaliente");
                break;
            case "B"://Para esta letra, el programa mostrra notable
                System.out.println("Notable");
                break;
            case "C"://Para esta letra, el programa muesta bien    
                System.out.println("Bien");
                break;          
            case "D"://Para esta letra, la nota es "suficiente"
                System.out.println("Suficiente");
                break;                              
            case "F"://Para esta letra, la nota es suspensa
                System.out.println("Suspendido");
                break;              
            default://La letra introducida no es correcta, por lo tanto el programa muesta error
                System.out.println("La letra introducida no es correcta");
                break;


        }
        scan.close();//Cerramos el objeto Scanner
    }
}