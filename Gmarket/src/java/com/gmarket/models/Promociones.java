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

public class Promociones implements Serializable {

    private static final long serialVersionUID = 1L;
  
    private Integer idpromociones;
   
    private String tipoValor;
  
    private String valorPromocion;
   
    private Date fechaInicial;
   
    private Date fechaFinal;
  
    private boolean estado;
 
    private boolean cero;
  
    private boolean uno;
  
    private boolean dos;
  
    private boolean tres;
 
    private boolean cuatro;
    
    private boolean cinco;
   
    private boolean seis;
   
    private boolean siete;
 
    private boolean ocho;
   
    private boolean nueve;
   
    private String tipoAplicadesde;
  
    private String aplicadesde;
  
    private String valoraplica;
 
    private String observacion;
   
    private Promocion idpromocion;
   

    public Promociones() {
    }

    public Promociones(Integer idpromociones) {
        this.idpromociones = idpromociones;
    }

    public Promociones(Integer idpromociones, String tipoValor, String valorPromocion, Date fechaInicial, Date fechaFinal, boolean estado, boolean cero, boolean uno, boolean dos, boolean tres, boolean cuatro, boolean cinco, boolean seis, boolean siete, boolean ocho, boolean nueve, String tipoAplicadesde, String aplicadesde, String valoraplica, String observacion) {
        this.idpromociones = idpromociones;
        this.tipoValor = tipoValor;
        this.valorPromocion = valorPromocion;
        this.fechaInicial = fechaInicial;
        this.fechaFinal = fechaFinal;
        this.estado = estado;
        this.cero = cero;
        this.uno = uno;
        this.dos = dos;
        this.tres = tres;
        this.cuatro = cuatro;
        this.cinco = cinco;
        this.seis = seis;
        this.siete = siete;
        this.ocho = ocho;
        this.nueve = nueve;
        this.tipoAplicadesde = tipoAplicadesde;
        this.aplicadesde = aplicadesde;
        this.valoraplica = valoraplica;
        this.observacion = observacion;
    }

    public Integer getIdpromociones() {
        return idpromociones;
    }

    public void setIdpromociones(Integer idpromociones) {
        this.idpromociones = idpromociones;
    }

    public String getTipoValor() {
        return tipoValor;
    }

    public void setTipoValor(String tipoValor) {
        this.tipoValor = tipoValor;
    }

    public String getValorPromocion() {
        return valorPromocion;
    }

    public void setValorPromocion(String valorPromocion) {
        this.valorPromocion = valorPromocion;
    }

    public Date getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaInicial(Date fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public boolean getCero() {
        return cero;
    }

    public void setCero(boolean cero) {
        this.cero = cero;
    }

    public boolean getUno() {
        return uno;
    }

    public void setUno(boolean uno) {
        this.uno = uno;
    }

    public boolean getDos() {
        return dos;
    }

    public void setDos(boolean dos) {
        this.dos = dos;
    }

    public boolean getTres() {
        return tres;
    }

    public void setTres(boolean tres) {
        this.tres = tres;
    }

    public boolean getCuatro() {
        return cuatro;
    }

    public void setCuatro(boolean cuatro) {
        this.cuatro = cuatro;
    }

    public boolean getCinco() {
        return cinco;
    }

    public void setCinco(boolean cinco) {
        this.cinco = cinco;
    }

    public boolean getSeis() {
        return seis;
    }

    public void setSeis(boolean seis) {
        this.seis = seis;
    }

    public boolean getSiete() {
        return siete;
    }

    public void setSiete(boolean siete) {
        this.siete = siete;
    }

    public boolean getOcho() {
        return ocho;
    }

    public void setOcho(boolean ocho) {
        this.ocho = ocho;
    }

    public boolean getNueve() {
        return nueve;
    }

    public void setNueve(boolean nueve) {
        this.nueve = nueve;
    }

    public String getTipoAplicadesde() {
        return tipoAplicadesde;
    }

    public void setTipoAplicadesde(String tipoAplicadesde) {
        this.tipoAplicadesde = tipoAplicadesde;
    }

    public String getAplicadesde() {
        return aplicadesde;
    }

    public void setAplicadesde(String aplicadesde) {
        this.aplicadesde = aplicadesde;
    }

    public String getValoraplica() {
        return valoraplica;
    }

    public void setValoraplica(String valoraplica) {
        this.valoraplica = valoraplica;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Promocion getIdpromocion() {
        return idpromocion;
    }

    public void setIdpromocion(Promocion idpromocion) {
        this.idpromocion = idpromocion;
    }

   
}
