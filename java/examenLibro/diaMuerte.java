import java.util.Scanner;

public class diaMuerte {

        public static String diaLibro(String fecha){
        Scanner sc = new Scanner(System.in);

        fecha = sc.next();

        String[] fechaSeparada = fecha.split("/");

        int dia = Integer.parseInt(fechaSeparada[0]);

        int mes = Integer.parseInt(fechaSeparada[1]);

        int anyo = Integer.parseInt(fechaSeparada[2]);

        String respuesta = "";

        if (dia == 23 && mes == 4) {
         
            respuesta = "SI";
        }else{
          
            respuesta = "NO";
        }


        return respuesta;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

         int casos = sc.nextInt();

            /*En este ejercicio tendria que hacer una forma de leer la fecha indicada con una funcion pero por algún motivo no soy capaz de que me funcione correctamente,
            mi idea era separar dia/mes/anyo para ver si el dia y mes coincidia con la fecha que se indica y si lo hace que devuelva un SI pero no soy capaz de hacer funcionar la funcion */

        for (int i = 0; i < casos; i++) {

            String muelto = "";

            String morido = diaLibro(muelto);

            System.out.println(morido);
        }

    sc.close();

    }
}
