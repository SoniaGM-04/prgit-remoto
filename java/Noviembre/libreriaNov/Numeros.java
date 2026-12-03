package libreriaNov;

public class Numeros {


    public static long potencia(int a, int b){
        int p = 1;
        for (int i = 0; i < b; i++) {
            p = p * a;
        }
        return p;
    }


    public static int cuentaDigitos(long num){

        String s = String.valueOf(num);
        return s.length();
        
        //return String.valueOf(num).lenght();

    }

/*
    public static int volteaNum(int num){

        int copia = num;

        if (copia>0) {
            copia = -copia;
        }

        int invertir = 0;

        while (copia > 0){
            int digitoFinal = copia % 10;
            invertir = (invertir * 10) + digitoFinal;
            copia /= 10;
        }
        if (num > 0){
            return invertir;
        }else{
            return -invertir;
        }

    }
*/

    public static long volteaNum(long num){

        String cad1 = String.valueOf(num);

        String cad2 = "";

        for (int i = cad1.length()-1; i >=0; i--) {
            cad2 = cad2 + cad1.charAt(i);
        }


        long l = Long.valueOf(cad2);

        return l;

    }


    public static boolean esCapicua(int num){

        if(num == volteaNum(num)){

            return true;

        }else{

            return false;

        }

    }


    public static boolean esPrimo(int num){

        boolean esprimo = true;

        if(num < 2){

            return false;

        }

        for (int i = 2; i < num; i++) {

            if (num % i == 0) {

                esprimo = false;

                break;

            }

        }

        return esprimo;

    }


    public static int siguientePrimo(int num){

        do{

            num++;

        }while(!esPrimo(num));
 
            return num;
        

    }


    public static int anteriorPrimo(int num){

        do{

            num--;

        }while(!esPrimo(num));

            return num;
        

    }


    public static long uneNumeros(int n1, int n2){

        String cad1 = String.valueOf(n1);

        String cad2 = String.valueOf(n2);

        String cad = cad1 + cad2;

        long num = Long.valueOf(cad);

        return num;

    }
    

    public static long uneNumerosMatematico(int n1, int n2){

        int digitos = cuentaDigitos(n2);

        long potencia = potencia(10, digitos);

        long num = (potencia * n1) + n2;

        return num;

    }
    

    public static int ordenaDigitos(int num){

        String n = String.valueOf(num);

        String solucion = "";

        for (int i = 0; i < 10; i++) {
            
            for (int j = 0; j < n.length(); j++) {
                
                if((n.charAt(j) - 48) == i){

                    solucion += i;
                    //solucion = solucion + i;

                }

            }

        }

        return Integer.valueOf(solucion);

    }
    

}
