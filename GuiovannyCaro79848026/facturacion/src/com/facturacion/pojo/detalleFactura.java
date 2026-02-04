/*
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
public class detalleFactura {
       private int id;
      private int idfactura;
    private int  cliente;
    private  String fecha;

     private char dato;
      private  String dato1;
      private  String dato2;
          private  String dato3;
              private  String dato4;
                  private  String dato5;
                  
 public detalleFactura(){
 }

    public detalleFactura(int idfactura, int cliente, String fecha, char dato, String dato1, String dato2, String dato3, String dato4, String dato5) {
        this.idfactura = idfactura;
        this.cliente = cliente;
        this.fecha = fecha;
        this.dato = dato;
        this.dato1 = dato1;
        this.dato2 = dato2;
        this.dato3 = dato3;
        this.dato4 = dato4;
        this.dato5 = dato5;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdfactura() {
        return idfactura;
    }

    public void setIdfactura(int idfactura) {
        this.idfactura = idfactura;
    }

    public int getCliente() {
        return cliente;
    }

    public void setCliente(int cliente) {
        this.cliente = cliente;
    }

   



   

    public  String getFecha() {
        return fecha;
    }

    public void setFecha( String fecha) {
        this.fecha = fecha;
    }

    public char getDato() {
        return dato;
    }

    public void setDato(char dato) {
        this.dato = dato;
    }

    public String getDato1() {
        return dato1;
    }

    public void setDato1(String dato1) {
        this.dato1 = dato1;
    }

    public String getDato2() {
        return dato2;
    }

    public void setDato2(String dato2) {
        this.dato2 = dato2;
    }

    public String getDato3() {
        return dato3;
    }

    public void setDato3(String dato3) {
        this.dato3 = dato3;
    }

    public String getDato4() {
        return dato4;
    }

    public void setDato4(String dato4) {
        this.dato4 = dato4;
    }

    public String getDato5() {
        return dato5;
    }

    public void setDato5(String dato5) {
        this.dato5 = dato5;
    }
 
   

    
    @Override
    public String toString() {
        return id + "|" +idfactura + "|" + cliente + "|" + fecha + "|" + dato + "|" + dato1 + "|" + dato2 + "|" + dato3 + "|" + dato4 + "|" + dato5 ;
    }

}
