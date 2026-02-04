package com.facturacion.models;
/**
 *
 * @author GCARO
 */
public class Opciond {

    private String valor;
    private String descripcion;

    public Opciond(String descripcion, String valor) {
        this.valor = valor;
        this.descripcion = descripcion;

    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return descripcion;
    }

}
