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

public class Recaudopromo implements Serializable {

    private static final long serialVersionUID = 1L;
  
    private Integer idrecpromocion;
   
    private Date promocionFinicial;
   
    private Date promocionFfinal;
   
    private Promociones idpromociones;
  
    private Recaudo idrecaudo;

    public Recaudopromo() {
    }

    public Recaudopromo(Integer idrecpromocion) {
        this.idrecpromocion = idrecpromocion;
    }

    public Integer getIdrecpromocion() {
        return idrecpromocion;
    }

    public void setIdrecpromocion(Integer idrecpromocion) {
        this.idrecpromocion = idrecpromocion;
    }

    public Date getPromocionFinicial() {
        return promocionFinicial;
    }

    public void setPromocionFinicial(Date promocionFinicial) {
        this.promocionFinicial = promocionFinicial;
    }

    public Date getPromocionFfinal() {
        return promocionFfinal;
    }

    public void setPromocionFfinal(Date promocionFfinal) {
        this.promocionFfinal = promocionFfinal;
    }

    public Promociones getIdpromociones() {
        return idpromociones;
    }

    public void setIdpromociones(Promociones idpromociones) {
        this.idpromociones = idpromociones;
    }

    public Recaudo getIdrecaudo() {
        return idrecaudo;
    }

    public void setIdrecaudo(Recaudo idrecaudo) {
        this.idrecaudo = idrecaudo;
    }

   
    
}
