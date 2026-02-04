/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.prueba.tecnica.servicioSOA;

import com.prueba.tecnica.aplicacion.ConsumirApi;
import com.prueba.tecnica.pojo.Datos;
import java.io.IOException;
import java.util.List;
import javax.jws.WebService;
import javax.jws.WebMethod;

/**
 *
 * @author Lenovo
 */
@WebService(serviceName = "wsOperacion")
public class wsOperacion {

     ConsumirApi d = new  ConsumirApi();
      @WebMethod(operationName = "listado")
    public List<Datos> listado() throws IOException {
         
         return d.ListadoDatos();
    }
  
    @WebMethod(operationName = "listadoDatos")
    public List<Datos> listadoDatos() throws IOException {
        
         return d.ConsumirApi();
    }

}
