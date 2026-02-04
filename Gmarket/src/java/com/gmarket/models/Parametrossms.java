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

public class Parametrossms implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Long idparametro;
   
    private String host;
   
    private String puerto;
   
    private String protocolo;
   
    private String nombre;

    public Parametrossms() {
    }

    public Parametrossms(Long idparametro) {
        this.idparametro = idparametro;
    }

    public Parametrossms(Long idparametro, String host, String puerto, String protocolo, String nombre) {
        this.idparametro = idparametro;
        this.host = host;
        this.puerto = puerto;
        this.protocolo = protocolo;
        this.nombre = nombre;
    }

    public Long getIdparametro() {
        return idparametro;
    }

    public void setIdparametro(Long idparametro) {
        this.idparametro = idparametro;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getPuerto() {
        return puerto;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public void setProtocolo(String protocolo) {
        this.protocolo = protocolo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


}
