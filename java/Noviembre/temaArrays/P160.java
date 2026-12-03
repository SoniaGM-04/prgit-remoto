import java.util.Scanner;

public class P160 {
    static Scanner sc = new Scanner(System.in);

    public static boolean triD(int[][] m){

        boolean triangular = true;

            for (int i = 1; i < m.length; i++) {

                for (int j = 0; j <= i-1; j++) {

                    if(m[i][j] != 0){

                        triangular = false;

                    }        

                }

            } 



        return triangular;
    }

    public static boolean triE(int[][] m){

        boolean triangular = true;

            for (int i = 0; i < m.length-1; i++) {

                for (int j = i +1; j < m.length; j++) {

                    if(m[i][j] != 0){

                        triangular = false;

                    }        

                }

            } 



        return triangular;
    }
    public static void main(String[] args) {
        

        int dim = sc.nextInt();

        while (dim !=0) {

            int[][] m = new int[3][3];

            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m.length; j++) {
                    m[i][j] = sc.nextInt();        
                }
            }    

            if (triD(m) || triE(m)){
                System.out.println("SI");
            }else{
                System.out.println("NO");
            }

            dim = sc.nextInt();
        }



    }
}
