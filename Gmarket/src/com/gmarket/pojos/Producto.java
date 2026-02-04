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
public class Producto {

    private String idproducto;
    private String descripcion;
    private int precio;
    private int iva;//0 = 0%,1=10%,2=16%,3=19%
    private String nota;

    public Producto(String idproducto, String descripcion, int precio, int iva, String nota) {
        this.idproducto = idproducto;
        this.descripcion = descripcion;
        this.precio = precio;
        this.iva = iva;
        this.nota = nota;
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
        return idproducto + "|" + descripcion + "|" + precio + "|" + iva + "|" + nota;
    }

}
