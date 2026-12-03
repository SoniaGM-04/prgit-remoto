import java.util.Scanner;
public class P252 {
static Scanner sc = new Scanner(System.in);

       public static boolean esPalindromo(String s){

        if (s.length()==1 || s.length() == 0) {

            return true;
            
        }

        if (s.charAt(0) == s.charAt(s.length()-1)) {

            return esPalindromo(s.substring(1,s.length()-1));

        }
            return false;
    
    }

    public static void main(String[] args) {
        
        String cadena = sc.nextLine();

        while (!cadena.equals("XXX")) {

            cadena = cadena.replace(" ", "");

            cadena = cadena.toLowerCase();

            if (esPalindromo(cadena)){

                System.out.println("SI");

            }else{

                System.out.println("NO");

            }

            cadena = sc.nextLine();
        }


        System.out.println(cadena);


    }
    
}