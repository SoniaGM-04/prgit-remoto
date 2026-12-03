package lib;

// Libreria de cadenas. Todos los metodos son public static con return.
// Si la cadena es null, los de contar devuelven 0 y los de texto devuelven "" o false.

public class Cadenas {

    public static int contarCaracteres(String s) {
        if (s == null) {
            return 0;
        }
        return s.length();
    }

    public static boolean esVocal(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
                || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public static int contarVocales(String s) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            if (esVocal(s.charAt(i))) {
                total++;
            }
        }
        return total;
    }

    public static int contarConsonantes(String s) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                if (esVocal(c) == false) {
                    total++;
                }
            }
        }
        return total;
    }

    public static int contarEspacios(String s) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                total++;
            }
        }
        return total;
    }

    public static int contarPalabras(String s) {
        if (s == null) {
            return 0;
        }
        String[] partes = s.split(" ");
        int total = 0;
        for (int i = 0; i < partes.length; i++) {
            if (partes[i].length() > 0) {
                total++;
            }
        }
        return total;
    }

    public static int contarDigitosEnCadena(String s) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                total++;
            }
        }
        return total;
    }

    public static int contarMayusculas(String s) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                total++;
            }
        }
        return total;
    }

    public static int contarMinusculas(String s) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                total++;
            }
        }
        return total;
    }

    public static boolean esPalindromo(String s) {
        if (s == null) {
            return false;
        }
        String limpia = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != ' ') {
                limpia = limpia + Character.toLowerCase(c);
            }
        }
        return limpia.equals(volteaCadena(limpia));
    }

    public static String volteaCadena(String s) {
        if (s == null) {
            return "";
        }
        String inversa = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            inversa = inversa + s.charAt(i);
        }
        return inversa;
    }

    // Cambia las vocales minusculas por numeros: a=1, e=2, i=3, o=4, u=5.
    public static String codificarVocales(String s) {
        if (s == null) {
            return "";
        }
        String codificada = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a') {
                codificada = codificada + '1';
            } else if (c == 'e') {
                codificada = codificada + '2';
            } else if (c == 'i') {
                codificada = codificada + '3';
            } else if (c == 'o') {
                codificada = codificada + '4';
            } else if (c == 'u') {
                codificada = codificada + '5';
            } else {
                codificada = codificada + c;
            }
        }
        return codificada;
    }

    public static String aMayusculas(String s) {
        if (s == null) {
            return "";
        }
        return s.toUpperCase();
    }

    public static String aMinusculas(String s) {
        if (s == null) {
            return "";
        }
        return s.toLowerCase();
    }

    public static boolean contieneLetra(String s, char letra) {
        if (s == null) {
            return false;
        }
        return s.indexOf(letra) >= 0;
    }

    public static int cuentaLetra(String s, char letra) {
        if (s == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letra) {
                total++;
            }
        }
        return total;
    }

    public static boolean empiezaCon(String s, String prefijo) {
        if (s == null || prefijo == null) {
            return false;
        }
        return s.startsWith(prefijo);
    }

    public static boolean terminaCon(String s, String sufijo) {
        if (s == null || sufijo == null) {
            return false;
        }
        return s.endsWith(sufijo);
    }

    public static String quitaEspacios(String s) {
        if (s == null) {
            return "";
        }
        return s.replace(" ", "");
    }

    public static String primeraPalabra(String s) {
        if (s == null) {
            return "";
        }
        String[] partes = s.split(" ");
        for (int i = 0; i < partes.length; i++) {
            if (partes[i].length() > 0) {
                return partes[i];
            }
        }
        return "";
    }

    public static String ultimaPalabra(String s) {
        if (s == null) {
            return "";
        }
        String[] partes = s.split(" ");
        for (int i = partes.length - 1; i >= 0; i--) {
            if (partes[i].length() > 0) {
                return partes[i];
            }
        }
        return "";
    }

    // Suma de numeros enteros separados por espacios, como "4 7 2 9 3".
    public static int sumaConSplit(String s) {
        if (s == null) {
            return 0;
        }
        String[] partes = s.split(" ");
        int suma = 0;
        for (int i = 0; i < partes.length; i++) {
            if (partes[i].length() > 0) {
                suma = suma + Integer.valueOf(partes[i]);
            }
        }
        return suma;
    }

    // Media de numeros enteros separados por espacios. Si no hay ninguno, 0.0.
    public static double mediaConSplit(String s) {
        if (s == null) {
            return 0.0;
        }
        String[] partes = s.split(" ");
        int suma = 0;
        int total = 0;
        for (int i = 0; i < partes.length; i++) {
            if (partes[i].length() > 0) {
                suma = suma + Integer.valueOf(partes[i]);
                total++;
            }
        }
        if (total == 0) {
            return 0.0;
        }
        return (double) suma / total;
    }
}
