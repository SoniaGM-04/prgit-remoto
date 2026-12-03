import java.util.Scanner;

public class A337{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        int[] arriba = new int[6];
        int[] abajo = new int[6];
        
    
        for (int i = 0; i < casos; i++) {
           int suma = 0;
           int suma2 = 0;

            for (int j = 0; j < arriba.length; j++) {
                arriba[i] = sc.nextInt();
                suma = suma + arriba[j];
                System.out.println(suma);
                
            }
                

            for (int k = 0; k < abajo.length; k++) {
                abajo[i] = sc.nextInt();  
                suma2 = suma2 + abajo[k];
                System.out.println(suma2);
            
            }

            
            if ((suma)% 2 == 0) {
                System.out.println("SI");
            }else{
                System.out.println("NO");
            }

        }   
    }
}