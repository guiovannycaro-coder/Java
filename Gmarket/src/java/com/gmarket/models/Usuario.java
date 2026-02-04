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

public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;
   
    private Integer idusuario;
  
    private String username;
   
    private String contrasena;
   
    private Date updatedAt;
   
    private boolean isActivo;
  
    private Boolean isCambiarcontrasena;
   

  
   

    public Usuario() {
    }

    public Usuario(Integer idusuario) {
        this.idusuario = idusuario;
    }

    public Usuario(Integer idusuario, String username, String contrasena, Date updatedAt, boolean isActivo) {
        this.idusuario = idusuario;
        this.username = username;
        this.contrasena = contrasena;
        this.updatedAt = updatedAt;
        this.isActivo = isActivo;
    }

    public Integer getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(Integer idusuario) {
        this.idusuario = idusuario;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean getIsActivo() {
        return isActivo;
    }

    public void setIsActivo(boolean isActivo) {
        this.isActivo = isActivo;
    }

    public Boolean getIsCambiarcontrasena() {
        return isCambiarcontrasena;
    }

    public void setIsCambiarcontrasena(Boolean isCambiarcontrasena) {
        this.isCambiarcontrasena = isCambiarcontrasena;
    }

   
    
}
