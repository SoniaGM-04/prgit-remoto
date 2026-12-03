import java.util.Scanner;
public class espera {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int DIAS = 7;

        int ncasos = sc.nextInt();

    for (int i = 0; i < ncasos; i++) {
        int mayor = -1;
        int posicion = 0;
    
        for (int j = 0; j < DIAS; j++) {
            int npacientes = sc.nextInt();
            if(npacientes > mayor){
                mayor = npacientes;
                posicion = j;
            }
        }   String dia ="";
            switch (posicion) {
            case 0: dia = "LUNES";
                break;
            case 1: dia = "MARTES";
                break;
            case 2: dia = "MIERCOLES";
                break;
            case 3: dia = "JUEVES";
                break;
            case 4: dia = "VIERNES";
                break;
            case 5: dia = "SABADO";
                break;
            case 6: dia = "DOMINGO";
                break;
        }
        System.out.println(dia);
    }
    }
}