public class identificacion {
    public static void main(String[] args) {


        int codigo = (int)(Math.random()*26 + 65);
            char cod = (char)codigo;

        int codigo2 = (int)(Math.random()*26 + 65);
            char cod2 = (char)codigo2;

        int codigo3 = (int)(Math.random()*26 + 65);
            char cod3 = (char)codigo3;

        int codigo4 = (int)(Math.random()*10);


      String codigoTotal = "" + cod + cod2 + cod3 + codigo4;
        System.out.println(codigoTotal);
        
    }
}