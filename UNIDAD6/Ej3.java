public class Ej3{
    public static void main(String[]args){
        
        int num1 = (int)(Math.random()*100);
        System.out.println(num1);

        int num2 = (int)(Math.random()*100);
        System.out.println(num2);

        int operacion =(int)(Math.random()*3);//Para cada numero del 0 al 2 se le asignará una operación
        if (operacion==0){//SUMA
            System.out.println("La operación a realizar será la SUMA");
            int resultado = num1+num2;
            System.out.println("El resultado de la suma de "+num1+" + "+num2+" es "+resultado);
        }else if(operacion==1){//RESTA
            System.out.println("La operación a realizar será la RESTA");
            int resultado = num1-num2;
            System.out.println("El resultado de la RESTA de "+num1+" - "+num2+" es "+resultado);

        }else{//multiplicacion
            System.out.println("La operación a realizar será la MUKTIPLICACION");
            int resultado = num1*num2;
            System.out.println("El resultado de la MULTIPLICACIÓN de "+num1+" * "+num2+" es "+resultado);

        }
        
        
        
    }
}