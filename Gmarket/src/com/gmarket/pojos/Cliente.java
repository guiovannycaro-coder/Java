/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.pojos;

/**
 *
 * @author Lenovo
 */
import com.gmarket.Util.Utilidades;
import java.util.Date;

public class Cliente {

    private String idcliente;
    private int IdTipo;
    private String Nombres;
    private String Apellidos;
    private String Direccion;
    private String Telefono;
    private int IdCiudad;

    public Cliente(String idcliente, int IdTipo, String Nombres, String Apellidos, String Direccion, String Telefono, int IdCiudad) {
        this.idcliente = idcliente;
        this.IdTipo = IdTipo;
        this.Nombres = Nombres;
        this.Apellidos = Apellidos;
        this.Direccion = Direccion;
        this.Telefono = Telefono;
        this.IdCiudad = IdCiudad;
    }


    

    public String getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(String idcliente) {
        this.idcliente = idcliente;
    }

    public int getIdTipo() {
        return IdTipo;
    }

    public void setIdTipo(int IdTipo) {
        this.IdTipo = IdTipo;
    }

    public String getNombres() {
        return Nombres;
    }

    public void setNombres(String Nombres) {
        this.Nombres = Nombres;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String Apellidos) {
        this.Apellidos = Apellidos;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public int getIdCiudad() {
        return IdCiudad;
    }

    public void setIdCiudad(int IdCiudad) {
        this.IdCiudad = IdCiudad;
    }

  



    @Override
    public String toString() {
        return idcliente + "|" + IdTipo + "|" + Nombres + "|" + Apellidos + "|"
                + Direccion + "|" + Telefono + "|" + IdCiudad ;
    }

}
