import java.util.Arrays;

public class Ej14ok {
    public static void main(String[] args) {
        int[] original = {4, 2, 7, 4, 2, 9, 7, 1, 2};
        System.out.println(Arrays.toString(original));

        int[]resultado= eliminaDuplicados(original);
        System.out.println(Arrays.toString(resultado));
    }
    
    public static int[] eliminaDuplicados(int[]original){
        int contador =0;
        int nuevo[]=new int[original.length];
        boolean repetido= false;
        original[0]= 8;
        for(int i=0; i<original.length;i++){
            int num = original[i];
            for(int r =0; i<original.length;r++){
                if(num==original[i]){
                    repetido= true;
                    contador++;
                }
            }

            if(!repetido){
                nuevo[i]=original[i];
            }
        }

        return nuevo;

    }
}
