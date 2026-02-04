/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.interfases;


import com.facturacion.pojo.Productos;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface ProductoInt {
    
        public String CrearProducto(Productos obj);
        
       public List<Productos> listProducto();
       
    public List<Productos> listByIdProducto(Integer idproducto);

    public String editProducto(Productos obj,int id);

    public String deleteProducto(int producto);

    public List<Productos>  findByNomProducto(String nombre);
}
