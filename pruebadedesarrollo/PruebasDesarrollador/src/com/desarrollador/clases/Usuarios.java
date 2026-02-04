/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.desarrollador.clases;

/**
 *
 * @author GCARO
 */
public class Usuarios {

    private String iDUsuario;
    private String nombre;
    private String apellidos;
    private int perfil;
    private String contrasena;

    public Usuarios(String iDUsuario, String nombre, String apellidos, int perfil, String contrasena) {
        this.iDUsuario = iDUsuario;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.perfil = perfil;
        this.contrasena = contrasena;
    }

    public String getiDUsuario() {
        return iDUsuario;
    }

    public void setiDUsuario(String iDUsuario) {
        this.iDUsuario = iDUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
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
        return iDUsuario + "|" + nombre + "|" + apellidos + "|" + perfil + "|" + contrasena;
    }
}
