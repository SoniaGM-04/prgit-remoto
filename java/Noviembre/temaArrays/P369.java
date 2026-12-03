import java.util.Scanner;

public class P369 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int entrada = sc.nextInt();

        while (entrada != 0) {

            String s = "";

            for (int i = 0; i < entrada; i++) {
                s += "1";
            }

            System.out.println(s);

            entrada = sc.nextInt();
        }

    }
}