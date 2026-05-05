import java.util.Scanner;
import java.util.Arrays;

public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la valor de las matrices: ");
        int matriz1[][] = new int[3][3];

        for(int i=0; i<3; i++){
            for(int j=0; i<3;i++){
                matriz1[i][j] =i;
            }
        }

        for (int[] fila:matriz1){
            for(int col: fila){
                System.out.println(col);
            }
            System.out.println("");
        }

        for(int[] fila:matriz1){
            System.out.println(Arrays.toString(fila));
        }
        

    }
}
