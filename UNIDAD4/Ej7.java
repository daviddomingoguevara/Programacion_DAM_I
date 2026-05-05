public class Ej7{//Crea un programa que sume un número byte y un número short, usando el castingimplícito para realizar la operación.
    public static void main(String[] args) {
        byte numeroByte = 10; //Número byte
        short numeroShort = 20; //Número short

        // Suma con casting implícito
        int suma = numeroByte + numeroShort; //El resultado se almacena en un int, ya que la suma de byte y short se promueve a int

        // Mostrar el resultado por pantalla
        System.out.println("La suma de " + numeroByte + " y " + numeroShort + " es: " + suma);//Muestro el resultado
    }

}