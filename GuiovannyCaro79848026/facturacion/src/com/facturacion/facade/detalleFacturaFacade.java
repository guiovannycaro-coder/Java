/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.facade;


import com.facturacion.interfases.detalleFacturaInt;
import com.facturacion.dto.detalleFacturaDto;

import com.facturacion.pojo.detalleFactura;




/**
 *
 * @author Lenovo
 */
public class detalleFacturaFacade implements detalleFacturaInt {


    @Override
    public String CrearDetalleFactura(detalleFactura obj) {
    detalleFacturaDto dtf = new detalleFacturaDto();
      String alert = "";
        String sql = "iNSERT INTO  detallefactura "
                + " (idfactura  ,"
                + " cliente ,"
                + " fecha ,"
                + " dato ,"
                + " dato1,"
                + " dato2,"
                + " dato3,"
                + " dato4,"
                + " dato5) values "
                + " ('" + obj.getIdfactura()+ "'  ,"
                + " '" + obj.getCliente()+ "'  ,"
                + " '" + obj.getFecha()+ "'  ,"
                + " '" + obj.getDato()+ "'  ,"
                + " '" + obj.getDato1()+ "'  ,"
                + " '" + obj.getDato2()+ "'  ,"
                + " '" + obj.getDato3()+ "'  ,"
                + " '" + obj.getDato4()+ "'  ,"
                + " '" + obj.getDato5()+ "' ) ; ";
        System.out.println("factura " + sql);
        alert = dtf.crearDetalleFactura(sql);

        return alert;

     
    }
    
    

    
}
