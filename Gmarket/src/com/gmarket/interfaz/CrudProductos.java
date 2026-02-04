/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaz;

import com.gmarket.pojos.Producto;

/**
 *
 * @author Lenovo
 */
public interface CrudProductos {

    public int numeroproductos();

    public Producto[] getProductos();

    public int posicionProduco(String producto);

    public String agregarProducto(Producto miProducto);

    public String modificarProducto(Producto miProducto, int pos);

    public String borrarProducto(int pos);

    public void GrabarProductos();


}
