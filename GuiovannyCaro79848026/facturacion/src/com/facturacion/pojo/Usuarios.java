/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.pojo;

/**
 *
 * @author Lenovo
 */
public class Usuarios {
      private int  id;
   private String idusuario;
    private String nombre;
    private String apellido;
    private int perfil;
    private String contrasena;
    
     public Usuarios() {
         
     }

    public Usuarios(String idusuario, String nombre, String apellido, int perfil, String contrasena) {
        this.idusuario = idusuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.perfil = perfil;
        this.contrasena = contrasena;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    
    public String getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(String idusuario) {
        this.idusuario = idusuario;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

 

    public int getPerfil() {
        return perfil;
    }

    public void setPerfil(int perfil) {
        this.perfil = perfil;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return   id + "|" +idusuario + "|" + nombre + "|" + apellido + "|" + perfil + "|" + contrasena;
    }
}

