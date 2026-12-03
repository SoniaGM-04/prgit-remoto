# Librería de Programación con Java

Librería para el examen de librerías. Son 105 métodos en 5 clases, todos `public static` con return, en el estilo de su profesor. Solo usa lo visto hasta UP4: variables, if/switch, for/while, char/String, split y Math.

## Qué es una librería

Una librería es una carpeta con clases que solo tienen métodos `static` con return. El programa que la usa no copia los métodos: los llama por su nombre.

Cada clase va en su archivo, con `package lib;` en la primera línea. Ejemplo, `lib/Numeros.java` empieza así:

```java
package lib;

public class Numeros {
    public static boolean esPrimo(int a) {
        // ...
        return true;
    }
}
```

## Cómo se usa

1. La carpeta `lib/` tiene que estar junto a tu programa, en la misma carpeta.
2. En tu programa, arriba del todo, importa la clase que vas a usar.
3. Llama al método con el nombre de la clase, un punto y el nombre del método. El método devuelve un valor: guárdalo en una variable o úsalo directamente.

```java
import lib.Numeros;

public class Prueba {
    public static void main(String[] args) {
        boolean primo = Numeros.esPrimo(7);
        System.out.println(primo); // true
        System.out.println(Numeros.cuentaDigitos(12345)); // 5
    }
}
```

Para compilar y ejecutar desde la carpeta del ZIP descomprimido:

```
javac -encoding UTF-8 PruebaLibreria.java lib/*.java && java PruebaLibreria
```

`PruebaLibreria.java` llama a los 105 métodos con un ejemplo cada uno y muestra el resultado. Todos los resultados están comprobados.

## Reglas de la librería

- División entera por cero devuelve 0. División con decimales por cero devuelve NaN.
- `anteriorPrimo` devuelve -1 si no hay primo anterior (con 2 o menos).
- `factorial` devuelve -1 con un número negativo.
- `potencia` con exponente negativo devuelve 0.
- `cuentaDigitos(0)` es 1. Con negativos cuenta igual que con positivos.
- Geometría usa `Math.PI`, no la constante 3.141592 del ejercicio de CalculosRadio.
- Los métodos de Examen1 que usan arrays (`cuantosBocadillos`, `masVendido`, `nAprobados`) no van en la librería: la librería solo usa split, como en su práctica. Sus ideas sí están aquí: `esNarcisista`, `esBestial` y `esImpar` son los métodos de Ex01, Ex02 y Ex03.

## lib/Numeros.java — 34 métodos

Los 9 primeros son los de su profesor. Los dos arreglos: `anteriorPrimo` ya no se cuelga con 2 o menos, y `cuentaDigitos` ya no devuelve 0 con negativos.

| Método | Qué hace |
|---|---|
| `int potencia(int a, int b)` | a elevado a b, con bucle. |
| `int cuentaDigitos(long a)` | Cuántos dígitos tiene el número. |
| `int volteaNum(int a)` | El número del revés. |
| `boolean esCapicua(int a)` | True si se lee igual del revés. |
| `boolean esPrimo(int a)` | True si es primo. 0, 1 y negativos no son primos. |
| `int siguientePrimo(int a)` | El primer primo mayor que a. |
| `int anteriorPrimo(int a)` | El primer primo menor que a, o -1 si no hay. |
| `int uneNumeros(int a, int b)` | Pega b detrás de a. Ejemplo: 12 y 34 dan 1234. |
| `int ordenaDigitos(int a)` | Sus dígitos ordenados de menor a mayor. |
| `long factorial(int n)` | El factorial de n. |
| `boolean esPar(int n)` | True si es par. |
| `boolean esImpar(int n)` | True si es impar. |
| `int sumaDigitos(int n)` | La suma de sus dígitos. |
| `int productoDigitos(int n)` | El producto de sus dígitos. |
| `double mediaDigitos(int n)` | La media de sus dígitos. |
| `int primerDigito(int n)` | Su primer dígito. |
| `int ultimoDigito(int n)` | Su último dígito. |
| `int digitoEnPosicion(int n, int pos)` | El dígito en esa posición, contando desde la izquierda. Si no existe, -1. |
| `int quitaUltimoDigito(int n)` | El número sin su último dígito. |
| `int pegaDigito(int n, int d)` | Pega el dígito d al final de n. |
| `int mcd(int a, int b)` | El máximo común divisor. |
| `int mcm(int a, int b)` | El mínimo común múltiplo. |
| `int numeroDeDivisores(int n)` | Cuántos divisores tiene. |
| `int sumaDivisores(int n)` | La suma de sus divisores propios. |
| `boolean esPerfecto(int n)` | True si es igual a la suma de sus divisores propios. |
| `boolean esAbundante(int n)` | True si la suma de sus divisores propios es mayor que él. |
| `boolean esNarcisista(int n)` | True si es igual a la suma de sus dígitos elevados al número de cifras. |
| `boolean esBestial(int n)` | True si tiene tres 6 seguidos. |
| `int cuentaPrimosHasta(int n)` | Cuántos primos hay hasta n. |
| `int sumaPrimosHasta(int n)` | La suma de los primos hasta n. |
| `int siguienteCapicua(int n)` | El primer capicúa mayor que n. |
| `boolean esPotenciaDeDos(int n)` | True si es potencia de 2. |
| `int sumaHasta(int n)` | La suma de 1 hasta n. |
| `boolean esMultiploDe(int n, int d)` | True si n es múltiplo de d. |

## lib/Cadenas.java — 23 métodos

| Método | Qué hace |
|---|---|
| `int contarCaracteres(String s)` | Cuántos caracteres tiene. |
| `boolean esVocal(char c)` | True si es una vocal. |
| `int contarVocales(String s)` | Cuántas vocales tiene. |
| `int contarConsonantes(String s)` | Cuántas consonantes tiene. |
| `int contarEspacios(String s)` | Cuántos espacios tiene. |
| `int contarPalabras(String s)` | Cuántas palabras tiene. |
| `int contarDigitosEnCadena(String s)` | Cuántos dígitos tiene. |
| `int contarMayusculas(String s)` | Cuántas mayúsculas tiene. |
| `int contarMinusculas(String s)` | Cuántas minúsculas tiene. |
| `boolean esPalindromo(String s)` | True si se lee igual del revés, sin mirar mayúsculas ni espacios. |
| `String volteaCadena(String s)` | La cadena del revés. |
| `String codificarVocales(String s)` | Cambia a por 1, e por 2, i por 3, o por 4 y u por 5. |
| `String aMayusculas(String s)` | La cadena en mayúsculas. |
| `String aMinusculas(String s)` | La cadena en minúsculas. |
| `boolean contieneLetra(String s, char letra)` | True si la letra está en la cadena. |
| `int cuentaLetra(String s, char letra)` | Cuántas veces sale esa letra. |
| `boolean empiezaCon(String s, String prefijo)` | True si empieza por ese prefijo. |
| `boolean terminaCon(String s, String sufijo)` | True si termina por ese sufijo. |
| `String quitaEspacios(String s)` | La cadena sin espacios. |
| `String primeraPalabra(String s)` | Su primera palabra. |
| `String ultimaPalabra(String s)` | Su última palabra. |
| `int sumaConSplit(String s)` | La suma de los números separados por espacios. |
| `double mediaConSplit(String s)` | La media de los números separados por espacios. |

## lib/Fechas.java — 11 métodos

| Método | Qué hace |
|---|---|
| `int minutos(String tiempo)` | Los minutos de una hora "HH:MM". El método de Santos Ej3. |
| `boolean esBisiesto(int a)` | True si el año es bisiesto, con la regla gregoriana. |
| `int diasEnMes(int mes, int anyo)` | Cuántos días tiene ese mes en ese año. |
| `boolean esFechaValida(int dia, int mes, int anyo)` | True si la fecha existe. |
| `String aHorasMinutosSegundos(int segundos)` | Los segundos como "H M S". Ejemplo: 3661 da "1 1 1". |
| `int horasDeSegundos(int segundos)` | Las horas completas de esos segundos. |
| `int minutosDeSegundos(int segundos)` | Los minutos que quedan después de quitar las horas. |
| `int segundosDeSegundos(int segundos)` | Los segundos que quedan después de quitar horas y minutos. |
| `int segundosTotales(int horas, int minutos, int segundos)` | Todo pasado a segundos. |
| `int diasHastaFinAnyo(String fecha)` | Los días que faltan para el 31 de diciembre, con una fecha "dd/mm" de diciembre. |
| `int bisiestosEntre(int anyo1, int anyo2)` | Cuántos años bisiestos hay entre los dos, incluidos. |

## lib/Geometria.java — 13 métodos

| Método | Qué hace |
|---|---|
| `double areaCirculo(double radio)` | El área del círculo. |
| `double circunferencia(double radio)` | La circunferencia del círculo. |
| `double diametro(double radio)` | El diámetro del círculo. |
| `double areaRectangulo(double base, double altura)` | El área del rectángulo. |
| `double perimetroRectangulo(double base, double altura)` | El perímetro del rectángulo. |
| `double areaCuadrado(double lado)` | El área del cuadrado. |
| `double perimetroCuadrado(double lado)` | El perímetro del cuadrado. |
| `double areaTriangulo(double base, double altura)` | El área del triángulo. |
| `double perimetroTriangulo(double a, double b, double c)` | El perímetro del triángulo. |
| `double volumenCilindro(double radio, double altura)` | El volumen del cilindro. |
| `double volumenEsfera(double radio)` | El volumen de la esfera. |
| `double areaEsfera(double radio)` | El área de la esfera. |
| `double volumenCubo(double lado)` | El volumen del cubo. |

## lib/Operaciones.java — 24 métodos

| Método | Qué hace |
|---|---|
| `int suma(int a, int b)` / `double suma(double a, double b)` | La suma. |
| `int resta(int a, int b)` / `double resta(double a, double b)` | La resta. |
| `int producto(int a, int b)` / `double producto(double a, double b)` | El producto. |
| `int division(int a, int b)` / `double division(double a, double b)` | La división. Con cero devuelve 0 o NaN. |
| `int resto(int a, int b)` | El resto de la división. |
| `int potencia(int a, int b)` | La potencia con bucle, sin Math.pow. |
| `int cuadrado(int a)` | El número al cuadrado. |
| `int cubo(int a)` | El número al cubo. |
| `int media(int a, int b)` | La media de dos números. |
| `int media(int a, int b, int c)` | La media de tres números. |
| `double media(double a, double b, double c)` | La media de tres números con decimales. |
| `double porcentaje(double cantidad, double tanto)` | El tanto por ciento de una cantidad. |
| `double descuento(double precio, double tanto)` | El precio después del descuento. |
| `double precioConIVA(double precio)` | El precio con IVA del 21%. |
| `int maximo(int a, int b)` / `double maximo(double a, double b)` | El mayor de los dos. |
| `int minimo(int a, int b)` / `double minimo(double a, double b)` | El menor de los dos. |
| `int valorAbsoluto(int a)` / `double valorAbsoluto(double a)` | El valor absoluto. |

## Ejemplos completos de uso

### 1. Numeros: decir si un número es primo y cuál es el siguiente

```java
import lib.Numeros;
import java.util.Scanner;

public class PruebaPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (Numeros.esPrimo(n)) {
            System.out.println("Es primo");
        } else {
            System.out.println("No es primo");
        }
        System.out.println(Numeros.siguientePrimo(n));
    }
}
```

### 2. Cadenas: radiografía de una frase

```java
import lib.Cadenas;
import java.util.Scanner;

public class PruebaFrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase = sc.nextLine();
        System.out.println(Cadenas.contarCaracteres(frase));
        System.out.println(Cadenas.contarVocales(frase));
        System.out.println(Cadenas.esPalindromo(frase));
        System.out.println(Cadenas.volteaCadena(frase));
    }
}
```

### 3. Fechas: minutos de varias duraciones y total en horas y minutos

```java
import lib.Fechas;
import java.util.Scanner;

public class PruebaTiempo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        String tiempo = sc.next();
        while (tiempo.equals("fin") == false) {
            total = total + Fechas.minutos(tiempo);
            tiempo = sc.next();
        }
        System.out.println(total / 60 + " horas y " + total % 60 + " minutos");
        System.out.println(Fechas.esBisiesto(2024));
    }
}
```

## Contenido del ZIP

- `lib/Numeros.java` — 34 métodos.
- `lib/Cadenas.java` — 23 métodos.
- `lib/Fechas.java` — 11 métodos.
- `lib/Geometria.java` — 13 métodos.
- `lib/Operaciones.java` — 24 métodos.
- `PruebaLibreria.java` — llama a los 105 métodos con un ejemplo cada uno.
- `guia-libreria.md` — esta guía.
