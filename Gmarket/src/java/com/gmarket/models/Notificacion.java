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

public class Notificacion implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Long idnotificacion;
 
    private int configId;
  
    private String tipo;
   
    private String email;
  
    private String emailAsunto;
  
    private String emailContenido;
   
    private String smsContent;
  
    private Long smsNumcel;
  
   
    private Date createdAt;

    public Notificacion() {
    }

    public Notificacion(Long idnotificacion) {
        this.idnotificacion = idnotificacion;
    }

    public Notificacion(Long idnotificacion, int configId, String tipo, Date createdAt) {
        this.idnotificacion = idnotificacion;
        this.configId = configId;
        this.tipo = tipo;
        this.createdAt = createdAt;
    }

    public Long getIdnotificacion() {
        return idnotificacion;
    }

    public void setIdnotificacion(Long idnotificacion) {
        this.idnotificacion = idnotificacion;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmailAsunto() {
        return emailAsunto;
    }

    public void setEmailAsunto(String emailAsunto) {
        this.emailAsunto = emailAsunto;
    }

    public String getEmailContenido() {
        return emailContenido;
    }

    public void setEmailContenido(String emailContenido) {
        this.emailContenido = emailContenido;
    }

    public String getSmsContent() {
        return smsContent;
    }

    public void setSmsContent(String smsContent) {
        this.smsContent = smsContent;
    }

    public Long getSmsNumcel() {
        return smsNumcel;
    }

    public void setSmsNumcel(Long smsNumcel) {
        this.smsNumcel = smsNumcel;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

   
    
}
