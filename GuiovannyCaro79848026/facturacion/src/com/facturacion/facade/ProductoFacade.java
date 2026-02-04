/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.facade;


import com.facturacion.interfases.ProductoInt;
import com.facturacion.dto.ProductoDto;
import com.facturacion.pojo.Productos;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Lenovo
 */
public class ProductoFacade implements ProductoInt {

        @Override
     public List<Productos> listProducto()
        {
        
          ProductoDto prod = new ProductoDto();
            ArrayList<Productos> list = new ArrayList<>();
                String sql = "select * from producto "
                + " ORDER BY idproducto ASC ";
                     return   prod.consListProductos(sql);
  
    }
    
    @Override
    public String CrearProducto(Productos obj) {
     ProductoDto prod = new ProductoDto();
      String alert = "";
        String sql = "iNSERT INTO  producto "
                + " (idproducto  ,"
                + " descripcion ,"
                + " iva,"
                + "precio,"
                 + "nota,"
                + "cantidad  ) values "
                + " ('" + obj.getIdproducto()+ "'  ,"
                + " '" + obj.getDescripcion()+ "'  ,"
                + " '" + obj.getIva()+ " ' ,"
                + " '" + obj.getPrecio()+ "'  ,"
                 + " '" + obj.getNota()+ "'  ,"
                + " " + obj.getCantidad()+ " ) ; ";
        System.out.println("Producto nuevo " + sql);
        alert = prod.Crear(sql);

        return alert;

     
    }

    @Override
    public List<Productos> listByIdProducto(Integer idproducto) {
        
          ProductoDto prod = new ProductoDto();
            ArrayList<Productos> list = new ArrayList<>();
                String sql = "select * from producto "
                + " WHERE "
                + " idproducto = " + idproducto+ " ORDER BY idproducto ASC ";
                     return   prod.consListProductos(sql);
  
    }
    
      public Productos listIdProducto(Integer idproducto) {
        
          ProductoDto prod = new ProductoDto();
            ArrayList<Productos> list = new ArrayList<>();
                String sql = "select * from producto "
                + " WHERE "
                + " idproducto = " + idproducto+ " ORDER BY id ASC ";
                     return   prod.consPosProductos(sql);
  
    }

    @Override
    public String editProducto(Productos obj,int id) {
     ProductoDto prod = new ProductoDto();
      String alert = "";
        String sql = "UPDATE producto SET "
                 + " idproducto  = '" + obj.getIdproducto()+ "' ,"
                + " descripcion  = '" + obj.getDescripcion()+ "' ,"
                + " iva  = '" + obj.getIva()+ " ',"
                + " precio = '" + obj.getPrecio()+ "' ,"
                + " nota = '" + obj.getNota()+ "' ,"
                  + " cantidad = '" + obj.getCantidad()+ "' "
                + " WHERE "
                + " id = " +id+ "";
    
        alert = prod.Editar(sql);

        return alert;
    }

    @Override
    public String deleteProducto(int producto) {
        ProductoDto prod = new ProductoDto();
      String alert = "";
        String sql = "delete  from producto "
                + " WHERE "
                + " idproducto =  " + producto+ " ";

        alert = prod.Eliminar(sql);

        return alert;
    }

    @Override
    public  List<Productos> findByNomProducto(String nombre) {
        ProductoDto prod = new ProductoDto();
                String sql = "select * from producto "
                + " WHERE "
                + " descripcion = " +nombre+ " ";
                
                return   prod.consListProductos(sql);
    }
    
    

            
               public  int  buscarByIdProducto(String nombre) {
         ProductoDto prod = new  ProductoDto();
                String sql = "select id from producto "
                + " WHERE "
                + " idproducto = '" +nombre+ "' ";
                System.out.println("id cliente  " + sql);
                return   prod.consIdProducto(sql);
    }
               
              
                       
                               public int buscarPosProducto(String producto){
       ProductoDto  client = new  ProductoDto();
            String sql = "select id from producto "
                + " where idproducto = '"+producto+"'";
                     return  client.consByIdproducto(sql);
      
     }  
}
