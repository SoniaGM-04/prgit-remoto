import java.util.Scanner;
public class Mario {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int nCasos = sc.nextInt();
        for (int i = 0; i < nCasos; i++) {
            int nMuros = sc.nextInt();

            int anterior = sc.nextInt();
            int sube = 0;
            int baja = 0;

            for (int j = 0; j < nMuros-1; j++) {
                int altura = sc.nextInt();

                if (altura > anterior){
                    sube++;
                }

                if (altura < anterior){
                    baja++;
                }

                anterior = altura;

            }
            
            System.out.println(sube + " "+ baja);

        }



    }
}