import java.util.Scanner;

public class Leyendo {

    static Scanner sc = new Scanner(System.in);

    public static int diasLeo (int pag_cap1, int pag_libro){

        int dias = pag_libro / pag_cap1;

        if(pag_libro % pag_cap1 !=0){
            dias++;
        }

        return dias;

       /* int diasNecesita = 0;

        for (int i = 0; pag_cap1 <= pag_libro ; i++) {

           diasNecesita = pag_libro/pag_cap1;

        }while (pag_cap1 == 0 && pag_libro == 0);
        
        /* En este ejercicio intenté hacer una función para dividir el numero de paginas que tenia el libro entero entre el numero del primer capitulo,
        me cuesta comprender como hacer que funcione la funcion (aunque en este caso creo que es por el for y el while) */        

    }

    public static void main(String[] args){

        int pagLeo = sc.nextInt();

        int pagLibro = sc.nextInt();

        int diasNecesita = 0;

        while (pagLibro != 0 && pagLeo != 0){
            diasNecesita = diasLeo(pagLeo, pagLibro);
        }

        System.out.println(diasNecesita);

    }
}