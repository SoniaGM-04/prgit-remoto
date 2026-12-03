package lib;

// Libreria de operaciones. Todos los metodos son public static con return.
// Division entera por cero devuelve 0. Division con decimales por cero devuelve NaN.

public class Operaciones {

    public static int suma(int a, int b) {
        return a + b;
    }

    public static double suma(double a, double b) {
        return a + b;
    }

    public static int resta(int a, int b) {
        return a - b;
    }

    public static double resta(double a, double b) {
        return a - b;
    }

    public static int producto(int a, int b) {
        return a * b;
    }

    public static double producto(double a, double b) {
        return a * b;
    }

    public static int division(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static double division(double a, double b) {
        if (b == 0) {
            return Double.NaN;
        }
        return a / b;
    }

    public static int resto(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a % b;
    }

    // Potencia con bucle, sin Math.pow, como en su Numeros.
    public static int potencia(int a, int b) {
        if (b < 0) {
            return 0;
        }
        int p = 1;
        for (int i = 0; i < b; i++) {
            p = p * a;
        }
        return p;
    }

    public static int cuadrado(int a) {
        return a * a;
    }

    public static int cubo(int a) {
        return a * a * a;
    }

    public static int media(int a, int b) {
        return (a + b) / 2;
    }

    public static int media(int a, int b, int c) {
        return (a + b + c) / 3;
    }

    public static double media(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    // Tanto por ciento de una cantidad. Ejemplo: porcentaje(200, 10) = 20.
    public static double porcentaje(double cantidad, double tanto) {
        return cantidad * tanto / 100;
    }

    // Precio despues de aplicar un descuento en tanto por ciento.
    public static double descuento(double precio, double tanto) {
        return precio - porcentaje(precio, tanto);
    }

    // Precio con IVA del 21 por ciento.
    public static double precioConIVA(double precio) {
        return precio * 1.21;
    }

    public static int maximo(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static double maximo(double a, double b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static int minimo(int a, int b) {
        if (a < b) {
            return a;
        }
        return b;
    }

    public static double minimo(double a, double b) {
        if (a < b) {
            return a;
        }
        return b;
    }

    public static int valorAbsoluto(int a) {
        if (a < 0) {
            return -a;
        }
        return a;
    }

    public static double valorAbsoluto(double a) {
        if (a < 0) {
            return -a;
        }
        return a;
    }
}
