/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class FuncionesGenericas {
    
    public double obtenerinteres(double capital,Date fechainicial,Date fechafinal){
    

        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm-dd");
        String fechaAnterior = sdf.format(fechainicial);
        System.out.println(fechaAnterior);

        String fechaDespues = sdf.format(fechafinal);
        System.out.println(fechaDespues);
        
         LocalDate Anterior = LocalDate.parse(fechaAnterior);
        LocalDate Posterior = LocalDate.parse(fechaDespues);

        double cantidadDias = ChronoUnit.DAYS.between(Anterior, Posterior);
        double valorinteres = 2;
        double interes = capital * valorinteres / 100 * cantidadDias;
        return interes;
    }
    
 
}
