import java.util.Scanner;

import libreriaNov.Operaciones;

public class Calculos {
static Scanner sc = new Scanner(System.in);

    public static void menu(){
        System.out.println("MENU de OPERACIONES");
        System.out.println("1-Suma");
        System.out.println("2-Resta");
        System.out.println("3-Productos");
        System.out.println("4-Division");
        System.out.println("5-Potencia");
        System.out.print("Elige opción: ");
    }

    public static int valor(){
        System.out.println("Dime un numero");
        int v = sc.nextInt();
        return v;
    }

    public static void main(String[] args){

        menu();

        int opcion = sc.nextInt();

        int a = valor();
        int b = valor();

        int result = 0;

        double d = Operaciones.suma(4.5, 3.2);
        double d2 = Operaciones.suma(d,7.0);

        switch (opcion) {
            case 1: result = Operaciones.suma(a,b);
                break;
            case 2: result = Operaciones.resta(a,b);
                break;
            case 3: result = Operaciones.producto(a,b);
                break;
            case 4: result = Operaciones.division(a,b);
                break;
            case 5: result = Operaciones.potencia(a,b);
                break;
            default: System.out.println("OPCION INCORRECTA");
                break;
        }
        System.out.println("El resultado es "+ result);
    }
}