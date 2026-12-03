package lib;

// Libreria de geometria. Todos los metodos son public static con return.
// Usa Math.PI, no la constante 3.141592 del ejercicio de CalculosRadio.

public class Geometria {

    public static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }

    public static double circunferencia(double radio) {
        return 2 * Math.PI * radio;
    }

    public static double diametro(double radio) {
        return 2 * radio;
    }

    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double perimetroRectangulo(double base, double altura) {
        return 2 * base + 2 * altura;
    }

    public static double areaCuadrado(double lado) {
        return lado * lado;
    }

    public static double perimetroCuadrado(double lado) {
        return 4 * lado;
    }

    public static double areaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    public static double perimetroTriangulo(double a, double b, double c) {
        return a + b + c;
    }

    public static double volumenCilindro(double radio, double altura) {
        return Math.PI * radio * radio * altura;
    }

    public static double volumenEsfera(double radio) {
        return (4.0 / 3.0) * Math.PI * radio * radio * radio;
    }

    public static double areaEsfera(double radio) {
        return 4 * Math.PI * radio * radio;
    }

    public static double volumenCubo(double lado) {
        return lado * lado * lado;
    }
}
