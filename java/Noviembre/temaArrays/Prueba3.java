import java.util.Arrays;

public class Prueba3 {

    public static void main(String[] args) {

        int[][] m = new int[3][3];

        int cont = 1;

        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {

                m[f][c] = (int) (Math.random() * 100 + 1);

                // Como son asimetricas y las columnas son más grandes lo siguente
                // no funciona:
                // "m[c][f] = 1;""
                for (int i = 0; i < m[f][c]; i++) {

                }

            }
            System.err.println(Arrays.toString(m[f]));

        }

        /*
         * String[][] m = new String[4][5];
         * 
         * for (int f = 0; f < 4; f++) {
         * for (int c = 0; c < 5; c++) {
         * char p = (char)((Math.random()*26)+65);
         * m[f][c] = "" + p;
         * Como son asimetricas y las columnas son más grandes lo siguente
         * no funciona:
         * "m[c][f] = 1;""
         * }
         * System.err.println(Arrays.toString(m[f]));
         * }
         */
    }
}
