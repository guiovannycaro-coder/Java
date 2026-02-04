/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

/**
 *
 * @author Lenovo
 */
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class PuntoCuatro {


    public static void main(String[] args) {

    FuncionesGenericas f = new FuncionesGenericas();

     String fecha1 = "2023-03-13";
        String fecha2 = "2023-04-13";
        
        try {
          DateFormat format = new SimpleDateFormat("yyyy-mm-dd");
          Date fechaAnterior = format.parse(fecha1);
        Date  fechaDespues = format.parse(fecha2);
        double capital = 1000000;

        
          double interes =   f.obtenerinteres(1000000,fechaAnterior, fechaDespues);
        System.out.println("intereses " + interes);
        
           }
        catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
