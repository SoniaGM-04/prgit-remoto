import java.util.Scanner;

public class P176 {
    static Scanner sc = new Scanner(System.in);

    public static int calculaMinas(char[][] c) {

        int celdas = 0;

        for (int i = 1; i < c.length - 1; i++) {
            for (int j = 1; j < c.length - 1; j++) {

                if (c[i][j] == '-') {
                    int minas = 0;
                    for (int k1 = i - 1; k1 <= i + 1; k1++) {
                        for (int k2 = j - 1; k2 <= j + 1; k2++) {
                            if (c[k1][k2] == '*') {
                                minas++;
                            }
                        }
                    }

                    if (minas >= 6) {
                        celdas++;
                    }

                }
            }
        }
        return celdas;
    }

    public static void main(String[] args) {

        int columna = sc.nextInt();

        int fila = sc.nextInt();

        while (fila != 0 && columna != 0) {

            char[][] m = new char[fila][columna];

            for (int i = 0; i < fila; i++) {
                String linea = sc.next();

                for (int j = 0; j < linea.length(); j++) {
                    m[i][j] = linea.charAt(j);
                }

            }

            System.out.println(calculaMinas(m));

            columna = sc.nextInt();
            fila = sc.nextInt();
        }
    }
}
