/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.facade;


import com.facturacion.interfases. FacturaInt;
import com.facturacion.dto.FacturaDto;
import com.facturacion.pojo.Factura;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Lenovo
 */
public class FacturaFacade implements FacturaInt {

        @Override
     public List<Factura> listFacturas()
        {
        
          FacturaDto prod = new FacturaDto();
            ArrayList<Factura> list = new ArrayList<>();
                String sql = "select * from factura "
                        + "join detallefactura on detallefactura.idfactura = factura.idfactura"
                + " ORDER BY id ASC ";
                     return   prod.consListFactura(sql);
  
    }
    
    @Override
    public String CrearFactura(Factura obj) {
    FacturaDto prod = new FacturaDto();
    
    obj.getCliente();
            
      String alert = "";
        String sql = "iNSERT INTO  factura "
                + " (idfactura  ,"
                + " cliente ,"
                    + " fecha ,"
                    + " observacion ,"
                    + "  direccionenvio,"
                + "  telefono) values "
                + " ('" + obj.getIdfactura()+ "'  ,"
                + " '" + obj.getCliente()+ "'  ,"
                   + " '" + obj.getFecha()+ "'  ,"
                   + " '" + obj.getObservacion()+ "'  ,"
                   + " '" + obj.getDireccionenvio()+ "'  ,"
                + " '" + obj.getTelefono()+ "' ) ; ";
        System.out.println("factura " + sql);
        alert = prod.CrearFactura(sql);

        return alert;

     
    }
    
   public int  getnumFactura(){
         FacturaDto prod = new FacturaDto();
                String sql = "select MAX(idfactura) as idfactura from factura ";
                System.out.println("id factura  " + sql);
                return   prod.consIdFactura(sql);
    }

    
}
