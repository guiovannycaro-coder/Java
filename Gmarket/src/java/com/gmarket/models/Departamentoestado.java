/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.models;

import java.io.Serializable;
import java.util.Collection;


/**
 *
 * @author guiovanny
 */

public class Departamentoestado implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private Integer iddepartamento;
   
    private String codoficial;
  

    private String nombre;
   
    private Double longitud;
 

  

    public Departamentoestado() {
    }

    public Departamentoestado(Integer iddepartamento) {
        this.iddepartamento = iddepartamento;
    }

    public Departamentoestado(Integer iddepartamento, String codoficial, String nombre) {
        this.iddepartamento = iddepartamento;
        this.codoficial = codoficial;
        this.nombre = nombre;
    }

    public Integer getIddepartamento() {
        return iddepartamento;
    }

    public void setIddepartamento(Integer iddepartamento) {
        this.iddepartamento = iddepartamento;
    }

    public String getCodoficial() {
        return codoficial;
    }

    public void setCodoficial(String codoficial) {
        this.codoficial = codoficial;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

   
}
