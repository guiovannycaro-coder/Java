/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.models;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;

import javax.persistence.Id;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;


/**
 *
 * @author guiovanny
 */

public class VistaRecaudo implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private BigInteger idrecaudo;
   
    private BigInteger idbenefactor;
   
    private BigInteger idbeneficiario;
    
    private BigInteger idpersona;
   
    private String nombreFamiliar;
   
    private String apellidoFamiliar;
  
    private String tipodocumentoFamiliar;
    
    private BigInteger numdocumentoFamiliar;
  
    private Long telefonoFamiliar;
   
    private String correoFamilar;
  
    private String td;
    
    private String pin;
   
    private String nombresApellidos;
    
    private Double valor;
   
    private String estado;
   
    private String log;
  
    private Date createdAt;
   
    private Date checkTelefoniaAt;
   
    private String establecimiento;
    
    private String codPago;
   
    private String tokenWtnpagos;
    
    private Integer idpasarela;
   
    private String telefonosms;
   
    private String ciudad;
   
    private String observacion;
   
    private String observacionAdicional;
  
    private String pasareladia;
   
    private Double valorcomision;
   
    private String numtransaccion;
   
    private Integer valorpromocion;
  
    private String promo;

    public VistaRecaudo() {
    }

    public BigInteger getIdrecaudo() {
        return idrecaudo;
    }

    public void setIdrecaudo(BigInteger idrecaudo) {
        this.idrecaudo = idrecaudo;
    }

    public BigInteger getIdbenefactor() {
        return idbenefactor;
    }

    public void setIdbenefactor(BigInteger idbenefactor) {
        this.idbenefactor = idbenefactor;
    }

    public BigInteger getIdbeneficiario() {
        return idbeneficiario;
    }

    public void setIdbeneficiario(BigInteger idbeneficiario) {
        this.idbeneficiario = idbeneficiario;
    }

    public BigInteger getIdpersona() {
        return idpersona;
    }

    public void setIdpersona(BigInteger idpersona) {
        this.idpersona = idpersona;
    }

    public String getNombreFamiliar() {
        return nombreFamiliar;
    }

    public void setNombreFamiliar(String nombreFamiliar) {
        this.nombreFamiliar = nombreFamiliar;
    }

    public String getApellidoFamiliar() {
        return apellidoFamiliar;
    }

    public void setApellidoFamiliar(String apellidoFamiliar) {
        this.apellidoFamiliar = apellidoFamiliar;
    }

    public String getTipodocumentoFamiliar() {
        return tipodocumentoFamiliar;
    }

    public void setTipodocumentoFamiliar(String tipodocumentoFamiliar) {
        this.tipodocumentoFamiliar = tipodocumentoFamiliar;
    }

    public BigInteger getNumdocumentoFamiliar() {
        return numdocumentoFamiliar;
    }

    public void setNumdocumentoFamiliar(BigInteger numdocumentoFamiliar) {
        this.numdocumentoFamiliar = numdocumentoFamiliar;
    }

    public Long getTelefonoFamiliar() {
        return telefonoFamiliar;
    }

    public void setTelefonoFamiliar(Long telefonoFamiliar) {
        this.telefonoFamiliar = telefonoFamiliar;
    }

    public String getCorreoFamilar() {
        return correoFamilar;
    }

    public void setCorreoFamilar(String correoFamilar) {
        this.correoFamilar = correoFamilar;
    }

    public String getTd() {
        return td;
    }

    public void setTd(String td) {
        this.td = td;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getNombresApellidos() {
        return nombresApellidos;
    }

    public void setNombresApellidos(String nombresApellidos) {
        this.nombresApellidos = nombresApellidos;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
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

    public Integer getIdpasarela() {
        return idpasarela;
    }

    public void setIdpasarela(Integer idpasarela) {
        this.idpasarela = idpasarela;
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
