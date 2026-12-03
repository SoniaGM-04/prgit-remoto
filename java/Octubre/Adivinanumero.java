import java.util.Scanner;
public class Adivinanumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int MAXINTENTO = 7;
        int intento = sc.nextInt();
        int contador = 0;  
        do{

            for (int i = 0; i < MAXINTENTO; i++) {
            int numeroSecreto = (int)((Math.random()*99)+1);
            }
            
        }while(contador != MAXINTENTO);{
                contador++;
    
        System.out.println(intento);

        }
    }
}