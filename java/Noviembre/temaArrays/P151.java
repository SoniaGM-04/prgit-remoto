import java.util.Arrays;
import java.util.Scanner;

public class P151 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int dim = sc.nextInt();

        while (dim !=0) {
            int[][] m = new int[dim][dim];
            
            for (int i = 0; i < dim; i++) {
                for (int j = 0; j < dim; j++) {
                    int n = sc.nextInt();
                }
            }
            boolean identidad = true;
            for (int i = 0; i < dim; i++) {
                for (int j = 0; j < dim; j++) {
                    int n = sc.nextInt();
                    
                    if ((i == j && m[i][j]!= 1) || (i != j && m[i][j] !=0)) {
                        identidad = false;
                    }
               
                }
            }
        }
            
    }
}
