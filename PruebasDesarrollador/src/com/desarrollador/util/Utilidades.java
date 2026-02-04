package com.desarrollador.util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Utilidades {

    public static boolean isNumeric(String cadena) {
        try {
            Integer.parseInt(cadena);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }

    }

    //////
    public static Date stringtodate(String Fecha) {
        SimpleDateFormat formatoDeFecha = new SimpleDateFormat("yyyy/MM/dd");

        Date aux = null;
        try {

            aux = formatoDeFecha.parse(Fecha);

        } catch (Exception ex) {

        }
        return aux;
    }

    public static String formatodate(Date fecha) {
        SimpleDateFormat formatoDeFecha = new SimpleDateFormat("yyyy/MM/dd");
        return formatoDeFecha.format(fecha);
    }

    public static int objectToInt(Object obj) {
        int numint = Integer.parseInt(objectToString(obj));
        return numint;
    }

    public static double objectToDouble(Object obj) {
        String str = obj.toString();
        Double numdouble = Double.valueOf(str).doubleValue();
        return numdouble;
    }

    public static boolean objectToBoolean(Object obj) {
        String strCadBoolean = objectToString(obj);
        Boolean booleano = new Boolean(strCadBoolean);
        return booleano;
    }

    public static String objectToString(Object obj) {
        String str = "";
        if (obj != null) {
            str = obj.toString();
        }
        return str;
    }

}
