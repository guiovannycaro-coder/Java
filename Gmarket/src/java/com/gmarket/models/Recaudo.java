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

public class Recaudo implements Serializable {

    private static final long serialVersionUID = 1L;
  
    private Long idrecaudo;
  
    private double valor;
  
    private String estado;
   
    private String log;
   
    private Date createdAt;
   
    private Date checkTelefoniaAt;
   
    private String establecimiento;
   
    private String codPago;
  
    private String tokenWtnpagos;
  
    private String telefonosms;
   
    private String ciudad;
    
    private String observacion;
   
    private String observacionAdicional;
   
    private String pasareladia;
   
    private Double valorcomision;
   
    private String numtransaccion;
    
    private Integer valorpromocion;
   
    private String promo;
   

    public Recaudo() {
    }

    public Recaudo(Long idrecaudo) {
        this.idrecaudo = idrecaudo;
    }

    public Recaudo(Long idrecaudo, double valor, String estado, Date createdAt, String establecimiento, String codPago) {
        this.idrecaudo = idrecaudo;
        this.valor = valor;
        this.estado = estado;
        this.createdAt = createdAt;
        this.establecimiento = establecimiento;
        this.codPago = codPago;
    }

    public Long getIdrecaudo() {
        return idrecaudo;
    }

    public void setIdrecaudo(Long idrecaudo) {
        this.idrecaudo = idrecaudo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getLog() {
        return log;
    }

    public void setLog(String log) {
        this.log = log;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getCheckTelefoniaAt() {
        return checkTelefoniaAt;
    }

    public void setCheckTelefoniaAt(Date checkTelefoniaAt) {
        this.checkTelefoniaAt = checkTelefoniaAt;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public String getCodPago() {
        return codPago;
    }

    public void setCodPago(String codPago) {
        this.codPago = codPago;
    }

    public String getTokenWtnpagos() {
        return tokenWtnpagos;
    }

    public void setTokenWtnpagos(String tokenWtnpagos) {
        this.tokenWtnpagos = tokenWtnpagos;
    }

    public String getTelefonosms() {
        return telefonosms;
    }

    public void setTelefonosms(String telefonosms) {
        this.telefonosms = telefonosms;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
    }

    public String getPasareladia() {
        return pasareladia;
    }

    public void setPasareladia(String pasareladia) {
        this.pasareladia = pasareladia;
    }

    public Double getValorcomision() {
        return valorcomision;
    }

    public void setValorcomision(Double valorcomision) {
        this.valorcomision = valorcomision;
    }

    public String getNumtransaccion() {
        return numtransaccion;
    }

    public void setNumtransaccion(String numtransaccion) {
        this.numtransaccion = numtransaccion;
    }

    public Integer getValorpromocion() {
        return valorpromocion;
    }

    public void setValorpromocion(Integer valorpromocion) {
        this.valorpromocion = valorpromocion;
    }

    public String getPromo() {
        return promo;
    }

    public void setPromo(String promo) {
        this.promo = promo;
    }

  
    
}
