public class Calculadora {
    //ATRIBUTOS
    int num1;
    int num2;
    char operador;

    //CONSTRUCTOR
    public Calculadora(int num1, int num2){
        this.num1 = num1;
        this.num2= num2;
        //this.operador=operador;
    }

    //SOBRECARGA DEL CONSTRUCTOR, para poder realizar diferentes operaciones aritméticas
    /*public Calculadora(int num1, int num2, char operador){
        this.num1= num1;
        this.num2=num2;
        this.operador = '+';
    }*/
    //METODOS
    public int suma(){
         return num1+num2;

    }

    public int resta(){
        return num1-num2;

    }

    public int multiplicacion(){
        return num1*num2;

    }

    public int division(){
        return num1/num2;
    }
}
