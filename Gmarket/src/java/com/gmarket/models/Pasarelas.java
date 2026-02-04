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

public class Pasarelas implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Long configidpasarela;
   
    private int configId;
  
    private String tipo;
   
    private String nombre;
   
    private String puerto;
   
    private String host;
  
    private String protocolo;

    public Pasarelas() {
    }

    public Pasarelas(Long configidpasarela) {
        this.configidpasarela = configidpasarela;
    }

    public Pasarelas(Long configidpasarela, int configId, String tipo, String nombre, String puerto, String host, String protocolo) {
        this.configidpasarela = configidpasarela;
        this.configId = configId;
        this.tipo = tipo;
        this.nombre = nombre;
        this.puerto = puerto;
        this.host = host;
        this.protocolo = protocolo;
    }

    public Long getConfigidpasarela() {
        return configidpasarela;
    }

    public void setConfigidpasarela(Long configidpasarela) {
        this.configidpasarela = configidpasarela;
    }

    public int getConfigId() {
        return configId;
    }

    public void setConfigId(int configId) {
        this.configId = configId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuerto() {
        return puerto;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public void setProtocolo(String protocolo) {
        this.protocolo = protocolo;
    }

    
}
