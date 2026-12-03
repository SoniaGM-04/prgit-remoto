import java.util.Scanner;
public class Sanfermines {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuantos toros hay?");
        int toros = sc.nextInt();
        int contador = 0;
        int max = 0;

        for (int i = 0; i < toros; i++) {
            contador++;
            
            int velToros = sc.nextInt();
            if (max < velToros) {
                max = velToros;
            }
            
            System.out.println(max);
        }while (contador != toros);

          


    }
    
}