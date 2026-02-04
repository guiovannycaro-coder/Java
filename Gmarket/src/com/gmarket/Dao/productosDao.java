/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.Dao;

import com.gmarket.interfaz.CrudProductos;
import com.gmarket.pojos.Producto;

import com.sun.org.apache.bcel.internal.generic.F2D;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Date;
/**
 *
 * @author Lenovo
 */
public class productosDao implements CrudProductos{
private int maxProductos = 100;
 private Producto misProductos[] = new Producto[maxProductos];
  private int contadorproductos = 0;

    public productosDao() {
         cargarproductos();
    }
  
  
    @Override
    
    public int numeroproductos() {
         return contadorproductos;
    }

    @Override
    public Producto[] getProductos() {
         return misProductos;
    }

    @Override
    public int posicionProduco(String producto) {
       for (int i = 0; i < contadorproductos; i++) {

            if (misProductos[i].getIdproducto().equals(producto)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public String agregarProducto(Producto miProducto) {
        if (contadorproductos == maxProductos) {

            return "se ha alcanzado el numero maximo de productos";
        }

        misProductos[contadorproductos] = miProducto;
        contadorproductos++;
        return "Producto Agregado oorrectamente";
    }

    @Override
    public String modificarProducto(Producto miProducto, int pos) {
        misProductos[pos].setDescripcion(miProducto.getDescripcion());
        misProductos[pos].setIva(miProducto.getIva());
        misProductos[pos].setNota(miProducto.getNota());
        misProductos[pos].setPrecio(miProducto.getPrecio());

        return "Producto modificado oorrectamente";
    }

    @Override
    public String borrarProducto(int pos) {
       for (int i = pos; i < contadorproductos - 1; i++) {
            misProductos[i] = misProductos[i + 1];
        }
        contadorproductos--;
        return "Producto eliminado oorrectamente";
    }

    @Override
    public void GrabarProductos() {
      FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("Data/productos.txt");
            pw = new PrintWriter(fw);

            for (int i = 0; i < contadorproductos; i++) {
                pw.println(misProductos[i].toString());
            }
        } catch (Exception err1) {
            err1.printStackTrace();
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception err2) {
                err2.printStackTrace();
            }

        }
    }


    public void cargarproductos() {
          File archivo = null;
        FileReader fr = null;
        BufferedReader br =null;
        
        try{
        archivo = new File("Data/productos.txt");
        fr = new FileReader(archivo);
        
        br = new BufferedReader(fr);
        int pos;
        String aux;
        String linea;
        
        
      String idproducto;
    String descripcion;
    int precio;
    int iva;//0 = 0%,1=10%,2=16%,3=19%
     String nota;

    
        while((linea = br.readLine()) != null){
        
            
        pos = linea.indexOf('|');
        aux = linea.substring(0, pos);
        idproducto = aux;
        linea = linea.substring(pos + 1);
        
        pos = linea.indexOf('|');
        aux = linea.substring(0, pos);
        descripcion = aux;
        linea = linea.substring(pos + 1);
        
          pos = linea.indexOf('|');
          aux = linea.substring(0, pos);
          precio = new Integer(aux);
          linea = linea.substring(pos + 1);
         
           pos = linea.indexOf('|');
          aux = linea.substring(0, pos);
          iva = new Integer(aux);
          linea = linea.substring(pos + 1);
          
       
         nota = linea;
        
          
        Producto miProducto;

        miProducto = new Producto(idproducto,descripcion,precio,iva,nota);
        misProductos[contadorproductos] = miProducto;
        contadorproductos++;
        
        }
        }catch(Exception e1){
          e1.printStackTrace();
        }finally{
        
        try{
        
        if(fr != null){
        fr.close();
        }
        }catch(Exception e2){
          e2.printStackTrace();
        
        
        }
        
        
        
        }
    }
    
        public void GrabarProducto() {

         GrabarProductos();

    }
    
}
