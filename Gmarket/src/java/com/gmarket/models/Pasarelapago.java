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

public class Pasarelapago implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Integer idpasarela;
   
    private String nombre;
  
    private String configXml;
  
    private Date updatedAt;
    
    private Double comision;
  
    

    public Pasarelapago() {
    }

    public Pasarelapago(Integer idpasarela) {
        this.idpasarela = idpasarela;
    }

    public Pasarelapago(Integer idpasarela, String nombre, String configXml, Date updatedAt) {
        this.idpasarela = idpasarela;
        this.nombre = nombre;
        this.configXml = configXml;
        this.updatedAt = updatedAt;
    }

    public Integer getIdpasarela() {
        return idpasarela;
    }

    public void setIdpasarela(Integer idpasarela) {
        this.idpasarela = idpasarela;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getConfigXml() {
        return configXml;
    }

    public void setConfigXml(String configXml) {
        this.configXml = configXml;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Double getComision() {
        return comision;
    }

    public void setComision(Double comision) {
        this.comision = comision;
    }

   
    
}
