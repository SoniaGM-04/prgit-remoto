import java.util.Arrays;

public class Prueba33 {

    public static void main(String[] args) {

        char[][] m = new char[5][5];

        int cont = 1;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = '.';

            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = '&';
                for (int k = 0; k < 5; k++) {
                    System.out.println(Arrays.toString(m[k]));
                }
                m[i][j] = '.';
            }
        }

    }
}