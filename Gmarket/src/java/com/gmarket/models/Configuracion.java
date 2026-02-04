/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.models;

import java.io.Serializable;
import java.util.Date;


/**
 *
 * @author guiovanny
 */

public class Configuracion implements Serializable {

    private static final long serialVersionUID = 1L;
  
    private Integer idparam;
  
    private String valor;
   
    private Date updatedAt;
  
 

    public Configuracion() {
    }

    public Configuracion(Integer idparam) {
        this.idparam = idparam;
    }

    public Configuracion(Integer idparam, String valor, Date updatedAt) {
        this.idparam = idparam;
        this.valor = valor;
        this.updatedAt = updatedAt;
    }

    public Integer getIdparam() {
        return idparam;
    }

    public void setIdparam(Integer idparam) {
        this.idparam = idparam;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

   
    
}
