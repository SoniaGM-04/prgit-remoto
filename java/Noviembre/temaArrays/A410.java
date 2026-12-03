import java.util.Arrays;
import java.util.Scanner;

public class A410 {
    public static int[] convertirArray(int n){
        String aux = String.valueOf(n);
        int[] x = new int[aux.length()];
        for (int i = 0; i < x.length; i++) {
            x[i] = aux.charAt(i) - 48;
        }
        return x;
    }
    public static boolean esSaltarin(int[] a){
        int z = 0;
        boolean w = true;
        for (int i = 0; i < a.length; i++) {
              if(a[z%a.length] == 0){
                w = false;
            }else{
                int z2 = z;
                z = z + a[z%a.length];
                a[z2%a.length] = 0;
            }
        }
        if (z%a.length != 0){
            w = false;
        }
       return w;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();
        for (int i = 0; i < casos; i++) {
            int n = sc.nextInt();
            //convertir numero en array de digitos
            int[] array = convertirArray(n);
            //recorrer array leyendo los digitos por saltos
            boolean resultado = esSaltarin(array);
            if(resultado){
                System.out.println("SALTARINES");
            }else{
                System.out.println("NORMALES");
            }
        }
    }
} 
