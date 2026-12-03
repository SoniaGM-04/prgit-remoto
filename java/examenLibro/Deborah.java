import java.util.Scanner;
public class Deborah {

        /*En este ejercicio tengo que insertar un número al cuál se le sumará la mitad del segundo número que debo insertar; si la mitad da decimal, se le quitará dicho decimal (si es 4,5 es 4)*/ 
    
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int noah = sc.nextInt();

            int deborah = sc.nextInt();

            noah = noah + (deborah/2);

            System.out.println(noah);
        }
        sc.close();
    }
}