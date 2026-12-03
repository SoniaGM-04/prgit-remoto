
public class diaLibro {

      public static String diaLibro(String fecha){
        
        String[] fechaSeparada = fecha.split("/");

        int dia = Integer.parseInt(fechaSeparada[0]);

        int mes = Integer.parseInt(fechaSeparada[1]);

        int anyo = Integer.parseInt(fechaSeparada[2]);

        String respuesta = "";

        if (dia == 23 && mes == 04 || mes == 4) {
            System.out.println("SI");
            respuesta = "SI";
        }else{
            System.out.println("NO");
            respuesta = "NO";
        }


        return respuesta;
    }

    
}
