import java.util.Scanner;

public class Potencia {

    public static int pow(int base,int exp){

        int p = 1;
        for (int i = 0; i < exp; i++) {
           p = p * base;
        }
        return p;

    }
        public static void main(String[] args){

            Scanner sc = new Scanner(System.in);

            System.out.println(pow(6, 7));


        }

}
