/*
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.pojo;

import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class Factura {
    
      private int id;
      private int idfactura;
      private int cliente;
      private  Date fecha;
      private  String observacion;
      private  String direccionenvio;
      private  String telefono;
   
                  
 public Factura(){
 }

    public Factura(int id, int idfactura, int cliente, Date fecha, String observacion, String direccionenvio, String telefono) {
        this.id = id;
        this.idfactura = idfactura;
        this.cliente = cliente;
        this.fecha = fecha;
        this.observacion = observacion;
        this.direccionenvio = direccionenvio;
        this.telefono = telefono;
    }

  



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdfactura() {
        return idfactura;
    }

    public void setIdfactura(int idfactura) {
        this.idfactura = idfactura;
    }

    public int getCliente() {
        return cliente;
    }

    public void setCliente(int cliente) {
        this.cliente = cliente;
    }

   

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getDireccionenvio() {
        return direccionenvio;
    }

    public void setDireccionenvio(String direccionenvio) {
        this.direccionenvio = direccionenvio;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

 
    
    @Override
    public String toString() {
        return  id + "|" + idfactura + "|" + cliente + "|" + fecha + "|" + observacion + "|" + direccionenvio + "|" + telefono ;
    }

}
