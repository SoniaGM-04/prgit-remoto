package lib;

// Libreria de numeros. Todos los metodos son public static con return.
// Los 9 primeros son los de su profesor, con dos arreglos:
// anteriorPrimo devuelve -1 si no hay primo anterior (antes se colgaba con a <= 2)
// y cuentaDigitos usa valor absoluto (antes devolvia 0 con negativos).
// El resto son metodos nuevos del mismo estilo.

public class Numeros {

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

    public static int cuentaDigitos(long a) {
        if (a == 0) {
            return 1;
        }
        if (a < 0) {
            a = -a;
        }
        int contador = 0;
        while (a > 0) {
            a /= 10;
            contador++;
        }
        return contador;
    }

    public static int volteaNum(int a) {
        int copia = a;
        if (copia < 0) {
            copia = -copia;
        }
        int invertir = 0;
        while (copia > 0) {
            int digitofin = copia % 10;
            invertir = (invertir * 10) + digitofin;
            copia = copia / 10;
        }
        if (a < 0) {
            return -invertir;
        } else {
            return invertir;
        }
    }

    public static boolean esCapicua(int a) {
        if (a == volteaNum(a)) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean esPrimo(int a) {
        if (a < 2) {
            return false;
        }
        int divisores = 0;
        for (int i = 1; i <= a; i++) {
            if (a % i == 0) {
                divisores = divisores + 1;
            }
        }
        if (divisores == 2) {
            return true;
        } else {
            return false;
        }
    }

    public static int siguientePrimo(int a) {
        int siguiente = a + 1;
        while (esPrimo(siguiente) == false) {
            siguiente++;
        }
        return siguiente;
    }

    public static int anteriorPrimo(int a) {
        if (a <= 2) {
            return -1;
        }
        int anterior = a - 1;
        while (esPrimo(anterior) == false) {
            anterior--;
        }
        return anterior;
    }

    public static int uneNumeros(int a, int b) {
        int digitos2 = cuentaDigitos(b);
        int operacion = (a * potencia(10, digitos2)) + b;
        return operacion;
    }

    public static int ordenaDigitos(int a) {
        int resultado = 0;
        int ultimodig = 0;
        int digitos = 0;
        for (int i = 0; i <= 9; i++) {
            digitos = a;
            while (digitos > 0) {
                ultimodig = digitos % 10;
                if (ultimodig == i) {
                    resultado = (resultado * 10) + ultimodig;
                }
                digitos = digitos / 10;
            }
        }
        return resultado;
    }

    // Metodos nuevos, del mismo estilo.

    public static long factorial(int n) {
        if (n < 0) {
            return -1;
        }
        long f = 1;
        for (int i = 2; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    public static boolean esPar(int n) {
        return n % 2 == 0;
    }

    public static boolean esImpar(int n) {
        return n % 2 != 0;
    }

    public static int sumaDigitos(int n) {
        if (n < 0) {
            n = -n;
        }
        int suma = 0;
        while (n > 0) {
            suma = suma + (n % 10);
            n = n / 10;
        }
        return suma;
    }

    public static int productoDigitos(int n) {
        if (n == 0) {
            return 0;
        }
        if (n < 0) {
            n = -n;
        }
        int producto = 1;
        while (n > 0) {
            producto = producto * (n % 10);
            n = n / 10;
        }
        return producto;
    }

    public static double mediaDigitos(int n) {
        if (n == 0) {
            return 0.0;
        }
        return (double) sumaDigitos(n) / cuentaDigitos(n);
    }

    public static int primerDigito(int n) {
        if (n < 0) {
            n = -n;
        }
        while (n >= 10) {
            n = n / 10;
        }
        return n;
    }

    public static int ultimoDigito(int n) {
        if (n < 0) {
            n = -n;
        }
        return n % 10;
    }

    // pos = 1 es el primer digito de la izquierda. Si no existe, devuelve -1.
    public static int digitoEnPosicion(int n, int pos) {
        if (n < 0) {
            n = -n;
        }
        int total = cuentaDigitos(n);
        if (pos < 1 || pos > total) {
            return -1;
        }
        int saltos = total - pos;
        for (int i = 0; i < saltos; i++) {
            n = n / 10;
        }
        return n % 10;
    }

    public static int quitaUltimoDigito(int n) {
        return n / 10;
    }

    // Pega el digito d al final de n. Si d no es un digito, devuelve n tal cual.
    public static int pegaDigito(int n, int d) {
        if (d < 0 || d > 9) {
            return n;
        }
        if (n < 0) {
            return n * 10 - d;
        }
        return n * 10 + d;
    }

    public static int mcd(int a, int b) {
        if (a < 0) {
            a = -a;
        }
        if (b < 0) {
            b = -b;
        }
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static int mcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        int m = mcd(a, b);
        if (a < 0) {
            a = -a;
        }
        if (b < 0) {
            b = -b;
        }
        return (a / m) * b;
    }

    public static int numeroDeDivisores(int n) {
        if (n <= 0) {
            return 0;
        }
        int total = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                total++;
            }
        }
        return total;
    }

    // Suma de los divisores propios (sin contar el propio numero).
    public static int sumaDivisores(int n) {
        if (n <= 1) {
            return 0;
        }
        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma = suma + i;
            }
        }
        return suma;
    }

    public static boolean esPerfecto(int n) {
        if (n <= 1) {
            return false;
        }
        return sumaDivisores(n) == n;
    }

    public static boolean esAbundante(int n) {
        if (n <= 0) {
            return false;
        }
        return sumaDivisores(n) > n;
    }

    public static boolean esNarcisista(int n) {
        if (n < 0) {
            return false;
        }
        int cifras = cuentaDigitos(n);
        int valor = n;
        int suma = 0;
        while (valor > 0) {
            int digito = valor % 10;
            suma = suma + potencia(digito, cifras);
            valor = valor / 10;
        }
        return suma == n;
    }

    public static boolean esBestial(int n) {
        if (n < 0) {
            n = -n;
        }
        int seises = 0;
        while (n > 0) {
            int digito = n % 10;
            if (digito == 6) {
                seises++;
                if (seises == 3) {
                    return true;
                }
            } else {
                seises = 0;
            }
            n = n / 10;
        }
        return false;
    }

    public static int cuentaPrimosHasta(int n) {
        int total = 0;
        for (int i = 2; i <= n; i++) {
            if (esPrimo(i)) {
                total++;
            }
        }
        return total;
    }

    public static int sumaPrimosHasta(int n) {
        int suma = 0;
        for (int i = 2; i <= n; i++) {
            if (esPrimo(i)) {
                suma = suma + i;
            }
        }
        return suma;
    }

    public static int siguienteCapicua(int n) {
        int siguiente = n + 1;
        while (esCapicua(siguiente) == false) {
            siguiente++;
        }
        return siguiente;
    }

    public static boolean esPotenciaDeDos(int n) {
        if (n <= 0) {
            return false;
        }
        while (n % 2 == 0) {
            n = n / 2;
        }
        return n == 1;
    }

    public static int sumaHasta(int n) {
        if (n <= 0) {
            return 0;
        }
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma = suma + i;
        }
        return suma;
    }

    public static boolean esMultiploDe(int n, int d) {
        if (d == 0) {
            return false;
        }
        return n % d == 0;
    }
}
