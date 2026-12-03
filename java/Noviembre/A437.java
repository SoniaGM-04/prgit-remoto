import java.util.Scanner;

public class A437 {

    public static String tiempoAnuncio(String hora){

        String[] tiempo = hora.split(":");

        int horas = Integer.parseInt(tiempo[0]);

        int minutos = Integer.parseInt(tiempo[1]);

        int segundos = Integer.parseInt(tiempo[2]);

        int total = horas * 3600 + minutos * 60 + segundos;

        int comienzo = 86400 - total;

        int horaAnuncio = comienzo / 3600;

        int minAnuncio = (comienzo % 3600) / 60;

        int segAnuncio = (comienzo % 3600) % 60;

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

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            String hora = sc.next();

            String horaTotal = tiempoAnuncio(hora);

            System.out.println(horaTotal);
        }


    }
}