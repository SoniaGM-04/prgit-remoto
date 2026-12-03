import java.util.Scanner;

public class P140 {
    static Scanner sc = new Scanner(System.in);

    public static String construir(String s){

        if(s.length() == 1){
            return s;
        }
        return s.charAt(0) + "+" + construir(s.substring(1));

    }
    
    public static String suma(int n){

        String cadena = "";

        String ncad = String.valueOf(n);

        int sum = 0;

        for (int i = 0; i < ncad.length(); i++) {
            
            int digito = ncad.charAt(i) -48;

            sum = sum + digito;
        }

        return construir(ncad) + "=" + sum;

    }
    public static void main(String[] args) {

        int n = sc.nextInt();

        while(){

        }
        
    }
    
}