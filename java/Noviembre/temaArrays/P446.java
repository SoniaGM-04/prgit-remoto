import java.util.Scanner;

public class P446 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Boolean awela = true;

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {

            String nombreAdivinar = sc.next();
            int cantNombres = Integer.valueOf(sc.next());
            for (int j = 0; j < cantNombres - 1; j++) {
                String intentoAcordar = sc.next();
                if (intentoAcordar.equals(nombreAdivinar)) {
                    awela = false;
                }
            }
            String intentoAcordar = sc.next();
            if (cantNombres == 1 || !intentoAcordar.equals(nombreAdivinar)) {
                awela = false;

            }
            if (awela == true) {
                System.out.println("VERDADERO");
            } else {
                System.out.println("FALSA");
            }
        }
    }
}
