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

public class Cuentamovimiento implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Long idmovimiento;
  
    private double valor;
  
    private String tipo;

  
    private String observaciones;
   
    private String pathAdjunto;
  
    private String estado;
 
    private String observacionesAnulacion;
  
  
    private Date updatedAt;
  
    private Date createdAt;
  
    private Cuenta idcuenta;
   

    public Cuentamovimiento() {
    }

    public Cuentamovimiento(Long idmovimiento) {
        this.idmovimiento = idmovimiento;
    }

    public Cuentamovimiento(Long idmovimiento, double valor, String tipo, String observaciones, String estado, Date updatedAt, Date createdAt) {
        this.idmovimiento = idmovimiento;
        this.valor = valor;
        this.tipo = tipo;
        this.observaciones = observaciones;
        this.estado = estado;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
    }

    public Long getIdmovimiento() {
        return idmovimiento;
    }

    public void setIdmovimiento(Long idmovimiento) {
        this.idmovimiento = idmovimiento;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getPathAdjunto() {
        return pathAdjunto;
    }

    public void setPathAdjunto(String pathAdjunto) {
        this.pathAdjunto = pathAdjunto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacionesAnulacion() {
        return observacionesAnulacion;
    }

    public void setObservacionesAnulacion(String observacionesAnulacion) {
        this.observacionesAnulacion = observacionesAnulacion;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Cuenta getIdcuenta() {
        return idcuenta;
    }

    public void setIdcuenta(Cuenta idcuenta) {
        this.idcuenta = idcuenta;
    }

  
    
}
