import libreriaNov.Numeros;
public class Prueba {
   
    public static void main(String[] args){

    //Contar los primos del 1 al 1000

        int contador = 0;

        for (int i = 0; i <= 1000; i++) {
            
            if (Numeros.esPrimo(i)) {
                
                System.out.println(i);

                contador++;

            }
        }

        System.out.println(contador);

    //Contar los capicua del 1000 al 9999

        int contador2 = 0;

        for (int j = 1000; j <= 9999; j++) {

            if (Numeros.esCapicua(j)) {

                System.out.println(j);

                contador2++;

            }
        }

        System.out.println("Primos totales "+contador);
        System.out.println("Capicua totales "+contador2);
       

    }

}
