/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.models;

import java.io.Serializable;


/**
 *
 * @author guiovanny
 */

public class Transmensajetexto implements Serializable {

    private static final long serialVersionUID = 1L;
  
    private Integer idmensajetxt;
    
    private String status;
   
    private String cantidadmensajes;
   
    private String valor;
   
    private String cantidadCaracteres;
   
    private String mensaje;
   
    private String idconfirmacion;
   
 

    public Transmensajetexto() {
    }

    public Transmensajetexto(Integer idmensajetxt) {
        this.idmensajetxt = idmensajetxt;
    }

    public Transmensajetexto(Integer idmensajetxt, String status, String cantidadmensajes, String valor, String cantidadCaracteres, String mensaje, String idconfirmacion) {
        this.idmensajetxt = idmensajetxt;
        this.status = status;
        this.cantidadmensajes = cantidadmensajes;
        this.valor = valor;
        this.cantidadCaracteres = cantidadCaracteres;
        this.mensaje = mensaje;
        this.idconfirmacion = idconfirmacion;
    }

    public Integer getIdmensajetxt() {
        return idmensajetxt;
    }

    public void setIdmensajetxt(Integer idmensajetxt) {
        this.idmensajetxt = idmensajetxt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCantidadmensajes() {
        return cantidadmensajes;
    }

    public void setCantidadmensajes(String cantidadmensajes) {
        this.cantidadmensajes = cantidadmensajes;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getCantidadCaracteres() {
        return cantidadCaracteres;
    }

    public void setCantidadCaracteres(String cantidadCaracteres) {
        this.cantidadCaracteres = cantidadCaracteres;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getIdconfirmacion() {
        return idconfirmacion;
    }

    public void setIdconfirmacion(String idconfirmacion) {
        this.idconfirmacion = idconfirmacion;
    }

    
    
}
