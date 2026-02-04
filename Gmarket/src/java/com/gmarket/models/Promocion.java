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

public class Promocion implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Integer idpromocion;
  
    private String nombre;
   
    private boolean estado;
  
    private String observacion;
  

    public Promocion() {
    }

    public Promocion(Integer idpromocion) {
        this.idpromocion = idpromocion;
    }

    public Promocion(Integer idpromocion, String nombre, boolean estado, String observacion) {
        this.idpromocion = idpromocion;
        this.nombre = nombre;
        this.estado = estado;
        this.observacion = observacion;
    }

    public Integer getIdpromocion() {
        return idpromocion;
    }

    public void setIdpromocion(Integer idpromocion) {
        this.idpromocion = idpromocion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

 
}
