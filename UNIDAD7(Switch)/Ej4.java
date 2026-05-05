import java.util.Scanner;//Importamos la clase Scanner para leer datos por teclado
public class Ej4{//Vamos a crear un programa para que, a partir de dos numeros, realizar la operación deseada
    public static void main(String[]args){
        int num1, num2;//Utilizamos int porque vamos a pedir nuemros enteros
        String operador;
        Scanner scan = new Scanner(System.in);//Creo el objeto Scanner
        System.out.println("Introduce el primer numero");
        num1 = scan.nextInt();
        System.out.println("Introduce el segundo numero");
        num2 = scan.nextInt();//Utilizamos strting para leer letras
        scan.nextLine();
        System.out.println("Introduce el operador deseado(+,-,*)");//Pedimos 
        operador = scan.nextLine();//Utilizamos string para leer el primer carcter de la cadena de texto


        switch(operador) {
            case  "+" ://Para el caracter +, el programa realizara la suma
                int suma = num1 + num2;
                System.out.println("El resultado de la suma es: "+suma);
                break;
            case  "-"://Para el caracter -, resta
                int resta = num1 - num2;
                System.out.println("El resultado de la resta es: "+resta);
                break;
            case "*"://Para *, multiplicacion    
                int multiplicacion = num1 * num2;
                System.out.println("El resultado de la multiplicacion es: "+multiplicacion);
                break;          
            default://El operador introducido no es correcto
                System.out.println("El operador introducido no es correcto");
                break;


        }
        scan.close();//Cerramos el objeto Scanner
    }


}