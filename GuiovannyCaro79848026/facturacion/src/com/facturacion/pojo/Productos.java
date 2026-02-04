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
public class Productos {
    
     private int id;
     private String idproducto;
    private String descripcion;
    private int iva;//0 = 0%,1=10%,2=16%,3=19%
    private int precio;
    private String nota;
    private int cantidad;
    
 public Productos(){
 }

    public Productos(int id, String idproducto, String descripcion, int iva, int precio, String nota, int cantidad) {
        this.id = id;
        this.idproducto = idproducto;
        this.descripcion = descripcion;
        this.iva = iva;
        this.precio = precio;
        this.nota = nota;
        this.cantidad = cantidad;
    }

 

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
 


    public String getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(String idproducto) {
        this.idproducto = idproducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getIva() {
        return iva;
    }

    public void setIva(int iva) {
        this.iva = iva;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return  id + "|" + idproducto + "|" + descripcion + "|" + iva   + "|" + precio + "|" + nota + "|" + cantidad;
    }

}
