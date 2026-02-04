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

public class Pais implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Integer idpais;
   
    private String nombre;
   
    private String codOficialIso;
   
    private String iso2;
   
    private String iso3;
   
    private Double latitud;
  
    private Double longitud;
  
    private String codpostal;
  
   

    public Pais() {
    }

    public Pais(Integer idpais) {
        this.idpais = idpais;
    }

    public Pais(Integer idpais, String nombre, String iso2, String iso3) {
        this.idpais = idpais;
        this.nombre = nombre;
        this.iso2 = iso2;
        this.iso3 = iso3;
    }

    public Integer getIdpais() {
        return idpais;
    }

    public void setIdpais(Integer idpais) {
        this.idpais = idpais;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodOficialIso() {
        return codOficialIso;
    }

    public void setCodOficialIso(String codOficialIso) {
        this.codOficialIso = codOficialIso;
    }

    public String getIso2() {
        return iso2;
    }

    public void setIso2(String iso2) {
        this.iso2 = iso2;
    }

    public String getIso3() {
        return iso3;
    }

    public void setIso3(String iso3) {
        this.iso3 = iso3;
    }

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getCodpostal() {
        return codpostal;
    }

    public void setCodpostal(String codpostal) {
        this.codpostal = codpostal;
    }

   
    
}
