package clases;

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
    
    public static Date stringtodate(String Fecha){
    SimpleDateFormat formatoDeFecha = new  SimpleDateFormat("YYYY/MM/DD");

    Date aux = null;
    try{
    
    aux = formatoDeFecha.parse(Fecha);
    
    
    }catch(Exception ex){
  
    }
  return aux;
    }
    
  
}
