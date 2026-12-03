import java.util.Scanner;

public class A216 {

    public static String gotas(int hora){
        int horaAnuncio = hora / 3600;

        int minAnuncio = (hora % 3600) / 60;

        int segAnuncio = (hora % 3600) % 60;

        String solucion = "";

        if (horaAnuncio < 10){
            solucion=solucion+"0";
        }

        solucion = solucion + horaAnuncio + ":";

        if (minAnuncio < 10){
            solucion=solucion+"0";
        }

        solucion = solucion + minAnuncio + ":";

        if (segAnuncio < 10){
            solucion=solucion+"0";
        }

        solucion = solucion + segAnuncio;

        return solucion;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int hora = sc.nextInt();

            String horaTotal = gotas(hora);

            System.out.println(horaTotal);

        }
    }
}