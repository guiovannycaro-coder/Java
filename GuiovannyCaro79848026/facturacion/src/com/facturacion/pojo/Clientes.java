/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.pojo;

import com.facturacion.Util.Utilidades;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class Clientes {
    private int Id;
    private String idcliente;
    private int Idtipo;
    private String nombres;
    private String apellidos;
    private String direccion;
    private String telefono;
    private int Idciudad;
    private Date fechanacimiento;
    private Date fechaingreso;
    
    public Clientes(){
    }

    public Clientes(int Id, String idcliente, int Idtipo, String nombres, String apellidos, String direccion, String telefono, int Idciudad, Date fechanacimiento, Date fechaingreso) {
        this.Id = Id;
        this.idcliente = idcliente;
        this.Idtipo = Idtipo;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.Idciudad = Idciudad;
        this.fechanacimiento = fechanacimiento;
        this.fechaingreso = fechaingreso;
    }


        public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }
    public String getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(String idcliente) {
        this.idcliente = idcliente;
    }

    public int getIdtipo() {
        return Idtipo;
    }

    public void setIdtipo(int Idtipo) {
        this.Idtipo = Idtipo;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getIdciudad() {
        return Idciudad;
    }

    public void setIdciudad(int Idciudad) {
        this.Idciudad = Idciudad;
    }

    public Date getFechanacimiento() {
        return fechanacimiento;
    }

    public void setFechanacimiento(Date fechanacimiento) {
        this.fechanacimiento = fechanacimiento;
    }

    public Date getFechaingreso() {
        return fechaingreso;
    }

    public void setFechaingreso(Date fechaingreso) {
        this.fechaingreso = fechaingreso;
    }



    @Override
    public String toString() {
        return     idcliente + "|" + Idtipo + "|" + nombres + "|" + apellidos + "|"
                + direccion + "|" + telefono + "|" + Idciudad + "|" + Utilidades.formatodate(fechanacimiento)
                + "|" + Utilidades.formatodate(fechaingreso);
    }

}
