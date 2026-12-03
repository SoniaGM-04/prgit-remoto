package libreriasExamen;

// Libreria de fechas y tiempo. Todos los metodos son public static con return.
// Las horas se escriben "HH:MM" y las fechas "dd/mm/aaaa".

public class Fechas {

    // Minutos que representa una hora "HH:MM", como el metodo minutos de Santos Ej3.
    // Si el formato no es valido, devuelve -1.
    public static int minutos(String tiempo) {
        if (tiempo == null || tiempo.length() < 5) {
            return -1;
        }
        int horas = Integer.valueOf("" + tiempo.charAt(0) + tiempo.charAt(1));
        int minutos = Integer.valueOf("" + tiempo.charAt(3) + tiempo.charAt(4));
        return horas * 60 + minutos;
    }

    public static boolean esBisiesto(int a) {
        if (a % 400 == 0) {
            return true;
        }
        if (a % 100 == 0) {
            return false;
        }
        return a % 4 == 0;
    }

    // Dias de un mes. Si el mes no es valido, devuelve 0.
    public static int diasEnMes(int mes, int anyo) {
        if (mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12) {
            return 31;
        }
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            return 30;
        }
        if (mes == 2) {
            if (esBisiesto(anyo)) {
                return 29;
            } else {
                return 28;
            }
        }
        return 0;
    }

    public static boolean esFechaValida(int dia, int mes, int anyo) {
        if (anyo <= 0) {
            return false;
        }
        if (mes < 1 || mes > 12) {
            return false;
        }
        if (dia < 1 || dia > diasEnMes(mes, anyo)) {
            return false;
        }
        return true;
    }

    // Segundos pasados a "H M S", como en el ejercicio de segundos a horas.
    public static String aHorasMinutosSegundos(int segundos) {
        if (segundos < 0) {
            return "0 0 0";
        }
        int horas = segundos / 3600;
        int minutos = (segundos % 3600) / 60;
        int resto = segundos % 60;
        return horas + " " + minutos + " " + resto;
    }

    public static int horasDeSegundos(int segundos) {
        if (segundos < 0) {
            return 0;
        }
        return segundos / 3600;
    }

    public static int minutosDeSegundos(int segundos) {
        if (segundos < 0) {
            return 0;
        }
        return (segundos % 3600) / 60;
    }

    public static int segundosDeSegundos(int segundos) {
        if (segundos < 0) {
            return 0;
        }
        return segundos % 60;
    }

    public static int segundosTotales(int horas, int minutos, int segundos) {
        return horas * 3600 + minutos * 60 + segundos;
    }

    // Dias que faltan, sin contar ese dia, para el 31 de diciembre.
    // La fecha es "dd/mm" de diciembre. Si no es de diciembre, devuelve -1.
    public static int diasHastaFinAnyo(String fecha) {
        if (fecha == null || fecha.length() < 5) {
            return -1;
        }
        int dia = Integer.valueOf("" + fecha.charAt(0) + fecha.charAt(1));
        int mes = Integer.valueOf("" + fecha.charAt(3) + fecha.charAt(4));
        if (mes != 12) {
            return -1;
        }
        return 31 - dia;
    }

    // Cuantos anyos bisiestos hay entre dos anyos, los dos incluidos.
    public static int bisiestosEntre(int anyo1, int anyo2) {
        int total = 0;
        for (int a = anyo1; a <= anyo2; a++) {
            if (esBisiesto(a)) {
                total++;
            }
        }
        return total;
    }
}
