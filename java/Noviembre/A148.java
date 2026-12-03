import java.util.Scanner;

public class A148 {

    public static int minutosFaltan(String hora){

        String[] tiempo = hora.split(":");

        int horas = Integer.parseInt(tiempo[0]);

        int minutos = Integer.parseInt(tiempo[1]);

        int total = horas * 60 + minutos;

        return 1440 - total;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

       /* System.out.println("¿Que hora es?");*/
        String hora = sc.next();

        while(!hora.equals("00:00")){

            int minutos = minutosFaltan(hora);

            System.out.println(minutos);

            hora = sc.next();
        }


   }
}