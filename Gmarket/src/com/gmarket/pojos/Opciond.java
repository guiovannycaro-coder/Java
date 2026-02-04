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
public class Opciond {

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return descripcion;
    }

    private String descripcion;
    private int valor;

    public Opciond(String descripcion, int valor) {
        this.descripcion = descripcion;
        this.valor = valor;
    }

}
