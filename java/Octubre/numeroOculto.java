import java.util.Scanner;
public class numeroOculto {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        final int MAX_INTENTOS = 7;
        int intento = 0;
        int numeroOculto = (int)(Math.random()*99) +1;
        boolean acierto = false;
        
        System.out.println("**** ADIVINA EL NUMERO ****");
        do{
            System.out.println("Dime un numero (1..100)");
            int miNumero = sc.nextInt();
            intento++;

            if (miNumero == numeroOculto) {
                acierto = true;
            }else{
                if (miNumero > numeroOculto) {
                    System.out.println("El oculto es MENOR que " + miNumero);
                }else{
                    System.out.println("El oculto es MAYOR que " + miNumero);
                }
            }

        }while(intento < MAX_INTENTOS && ! acierto);

        if (acierto) {
            System.out.println("Felicidades");
        }else{
            System.out.println("Que pena el numero era: "+numeroOculto);
        }



    }
    
}