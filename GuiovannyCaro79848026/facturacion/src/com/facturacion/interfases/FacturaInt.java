/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.interfases;


import com.facturacion.pojo.Factura;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface FacturaInt {
    
     public String CrearFactura(Factura obj);
     
      public List<Factura> listFacturas();
        
       
}
