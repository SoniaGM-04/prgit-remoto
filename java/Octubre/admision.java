import java.util.Scanner;
public class admision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Cuantos pacientes entran?
        int pacientes = sc.nextInt();

        //indica el año de nacimiento

        
        for (int i = 0; i < pacientes; i++) {
            double anyoNacimiento = sc.nextInt();
            if (2026 - anyoNacimiento >= 71) {

                System.out.println("GERIATRIA");
               
            } else if(2026 - anyoNacimiento <= 14) {

                System.out.println("PEDIATRIA");
             
            } else {

                System.out.println("GENERAL");
                
            }
            

        }

        

    }
}