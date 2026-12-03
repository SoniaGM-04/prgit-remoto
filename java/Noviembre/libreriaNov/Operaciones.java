package libreriaNov;

public class Operaciones {

    public static int suma(int a, int b){
        return a + b;
    }
     public static double suma(double a, double b){
        return a + b;
    }

    public static int resta(int a, int b){
        return a - b;
    }

    public static int producto(int a, int b){
        return a * b;
    }

    public static int division(int a, int b){
        return a / b;
    }

    public static int potencia(int a, int b){
        int p = 1;
        for (int i = 0; i < b; i++) {
            p = p * a;
        }
        return p;
    }
}