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

public class Cuenta implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Integer idcuenta;
   
    private double valEntradas;
  
    private double valSalidas;
  
    private double valSaldo;
   
    private boolean isActiva;
  
    private Double valcomision;
  


    public Cuenta() {
    }

    public Cuenta(Integer idcuenta) {
        this.idcuenta = idcuenta;
    }

    public Cuenta(Integer idcuenta, double valEntradas, double valSalidas, double valSaldo, boolean isActiva) {
        this.idcuenta = idcuenta;
        this.valEntradas = valEntradas;
        this.valSalidas = valSalidas;
        this.valSaldo = valSaldo;
        this.isActiva = isActiva;
    }

    public Integer getIdcuenta() {
        return idcuenta;
    }

    public void setIdcuenta(Integer idcuenta) {
        this.idcuenta = idcuenta;
    }

    public double getValEntradas() {
        return valEntradas;
    }

    public void setValEntradas(double valEntradas) {
        this.valEntradas = valEntradas;
    }

    public double getValSalidas() {
        return valSalidas;
    }

    public void setValSalidas(double valSalidas) {
        this.valSalidas = valSalidas;
    }

    public double getValSaldo() {
        return valSaldo;
    }

    public void setValSaldo(double valSaldo) {
        this.valSaldo = valSaldo;
    }

    public boolean getIsActiva() {
        return isActiva;
    }

    public void setIsActiva(boolean isActiva) {
        this.isActiva = isActiva;
    }

    public Double getValcomision() {
        return valcomision;
    }

    public void setValcomision(Double valcomision) {
        this.valcomision = valcomision;
    }

  
    
}
