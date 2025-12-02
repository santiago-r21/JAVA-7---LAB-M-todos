public class Metodos {
    public static void main(String[] args) {

    }

    public static boolean validarPeso(double peso) {
        if (peso > 0 && peso <= 50) {
            return true;
        } else {
            return false;
        }
    }

    public static int calcularTarifaBase(double peso) {
        if (peso >= 0 && peso <= 1) {
            return 5;
        } else if (peso >= 1 && peso <= 5) {
            return 10;
        } else if (peso >= 5 && peso <= 20) {
            return 20;
        } else if (peso >= 20 && peso <= 50) {
            return 50;
        } else {
            return 0;
        }
    }

    public static int calcularRecargoDistancia(int km) {
        if (km < 10) {
            return 0;
        } else if (km >= 10 && km <= 50) {
            return 5;
        } else if (km >= 50 && km <= 200) {
            return 5;
        } else {
            return 30;
        }
    }

    public static int calcularRecargoTipo(String tipo) {
        if (tipo.equalsIgnoreCase("normal")) {
            return 0;
        } else if (tipo.equalsIgnoreCase("express")) {
            return 15;
        } else if (tipo.equalsIgnoreCase("prioritario")) {
            return 30;
        } else {
         return -1;
        }
    }

    public static String generarResumen(double peso,int km,String tipo) {
    String separador="";

    String dato1="";
    String dato2="";
    String dato3="";
    String dato4="";
    String resumen="";

        for (int i =0;i<20;i++) {
            separador += "-";
        }
         resumen+=separador;
        String Titulo="Resumen de envio\n";
        resumen+=separador+"\n";
        resumen += dato1="el peso del envio es: \n"+peso;
            resumen+=separador+"\n";
        resumen+= dato2="la distancia es de: \n"+km;
            resumen+=separador+"\n";
         resumen+= dato3="su envio es: \n"+tipo;
            resumen+=separador+"\n";

    return resumen;

    }
}










