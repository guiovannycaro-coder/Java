/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.util;

/**
 *
 * @author guiovanny
 */
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.text.DateFormat;
import java.util.concurrent.ExecutionException;

import static javax.swing.JOptionPane.showInputDialog;

public class formatearfecha {

    
        public static  void Operations() {
    
    try {
            DateFormat f = DateFormat.getDateInstance(DateFormat.SHORT);
            String str1 = showInputDialog("Ingrese primera fecha "); // Formato “dd/mm/aa”
Date date1 = f.parse(str1);
            String str2 = showInputDialog("Ingrese segunda fecha"); // Formato “dd/mm/aa”
Date date2 = f.parse(str2);
            Calendar cal1 = new GregorianCalendar();
            cal1.setTime(date1);
            Calendar cal2 = new GregorianCalendar();
            cal2.setTime(date2);
            System.out.println(
            "Fecha Inicial: " + f.format(cal1.getTime()) +
            "\t Fecha Final: " + f.format(cal2.getTime())
            );
String str3 = showInputDialog("Ingrese fecha a comprobar:"); // Formato “dd/mm/aa”
Date date3 = f.parse(str3);
            Calendar cal3 = new GregorianCalendar();
            cal3.setTime(date3);

            if (cal3.after(cal1) && cal3.before(cal2)) {
                System.out.println(f.format( "La fecha " + cal3.getTime() ) + "esta dentro del rango");
}else{
System.out.println(
                "La fecha " + f.format(cal3.getTime()) + " esta fuera del rango ");
}}catch (Exception e) {

        }

    }

    public static void main(String[] args) {
        
        formatearfecha f = new formatearfecha();
        
        f.Operations();
        String fechaYHora = f.obtenerFechaYHoraActual();
        
        System.out.println("fecha y hora actual "+ fechaYHora);

        SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");

        Date FechaInicial = null;
        Date FechaFinal = null;

        Date fechaini = null;
        Date fechafinal = null;

        Date FInicial = null;
        Date FFinal = null;

        Date fini = null;
        Date ffinal = null;
        String dateini1 = "";

        String datefinal2 = "";
        String datef2 = "";

        try {

            String dateinicial1 = "8-Jun-2020";
            fechaini = formatter.parse(dateinicial1);

            dateini1 = "9-Jun-2020";
            FechaInicial = formatter.parse(dateini1);

            datefinal2 = "11-Jun-2020";
            datef2 = "10-Jun-2020";

            fechafinal = formatter.parse(datefinal2);
            FechaFinal = formatter.parse(datef2);

            System.out.println("nuevo format fecha inicial 2:  FechaInicial " + dateini1);

            System.out.println("nuevo format fecha inicial 1:" + formatter.format(fechaini));

            System.out.println("nuevo format fecha final 1: " + formatter.format(fechafinal));

            System.out.println("nuevo format fecha final 2 : " + datef2);

        } catch (ParseException e) {
            e.printStackTrace();
        }

        if (FechaInicial.after(fechaini) && FechaFinal.after(fechafinal)) {
            System.out.println("fecha inicial: " + dateini1);
            System.out.println("fecha final: " + datef2);
            System.out.println("esta dentro del rango");
        }
    }

    public static String obtenerFechaYHoraActual() {

        String fecha = "";
        String formato = "yyyy-MM-dd HH:mm:ss";
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern(formato);
        LocalDateTime ahora = LocalDateTime.now();
        fecha = formateador.format(ahora);

        return fecha;
    }
}
