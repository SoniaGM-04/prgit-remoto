import libreriaNov.Numeros;
import java.util.Scanner;
public class Kaprekar {
   
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int contador = 0;

        while (num != 6174 & num !=0) {
            
            int ascendente = Numeros.ordenaDigitos(num);

            int descendente = (int) Numeros.volteaNum(ascendente);

                int digitos = Numeros.cuentaDigitos(ascendente);

                if (digitos < 4) {
                    descendente *= Numeros.potencia(10, 4 - digitos);
                }

            num = descendente - ascendente;

            System.out.println(descendente + " - " + ascendente + " = " + num);

            contador++;

        }

        System.out.println(contador);
    }
}