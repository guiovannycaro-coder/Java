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
public class Barrio implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer idbarrio;
    private Integer idlocalidad;
    private String codoficial;

    private String nombre;

    private String observaciones;

    private Double latitud;

    private Double longitud;

    public Barrio() {
    }

    public Barrio(Integer idbarrio) {
        this.idbarrio = idbarrio;
    }

    public Barrio(Integer idbarrio, String nombre) {
        this.idbarrio = idbarrio;
        this.nombre = nombre;
    }

    public Integer getIdbarrio() {
        return idbarrio;
    }

    public void setIdbarrio(Integer idbarrio) {
        this.idbarrio = idbarrio;
    }

    public String getCodoficial() {
        return codoficial;
    }

    public void setCodoficial(String codoficial) {
        this.codoficial = codoficial;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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

    public Integer getIdlocalidad() {
        return idlocalidad;
    }

    public void setIdlocalidad(Integer idlocalidad) {
        this.idlocalidad = idlocalidad;
    }

}
