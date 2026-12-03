import java.util.Scanner;
public class Sandra {

    static Scanner sc = new Scanner(System.in);

    public static boolean estanteCorrecto(String novelas){

        char prime = novelas.charAt(0);
        boolean resultado = true;

        for (int i = 1; i < novelas.length(); i++) {

            if(prime != novelas.charAt(i)){
                resultado = false;
            }
        }
        return resultado;

        /*
        boolean estante;
        if (novelas == "A" || novelas == "M" || novelas == "H" || novelas == "R" || novelas == "F") {
            estante = true;
        }else{
            estante = false;
        }
        */
    }

    /*En este ejercicio intenté que con la función mirase las letras clave para que dijese TRUE pero no se como hacer que me haga que si hay una que es diferente me salga false, 
    a lo mejor si hiciese que la funcion leyese todos los caracteres de la cadena, que mire que sean igual al primer caracter que lee y si no lo es que salga FALSE, pero no sabria como hacerlo */

    public static void main(String[] args){

        while (sc.hasNext()){

            String estante = sc.nextLine();

            boolean correcto = estanteCorrecto(estante);

            if (correcto){
                System.out.println("CONTENTA");
            }else{
                System.out.println("ENFADADA");
            }
        }
    /* 
        String estante = sc.next();

        boolean correcto = estanteCorrecto(estante);

        if (correcto = true) {

             System.out.println("CONTENTA"); 

        }else if(correcto = false){

        System.out.println("ENFADADA");

        }
     */
    }
}