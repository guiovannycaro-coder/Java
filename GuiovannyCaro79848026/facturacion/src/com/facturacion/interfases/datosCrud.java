/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.interfases;

import com.facturacion.pojo.Clientes;
import com.facturacion.pojo.Productos;
import com.facturacion.pojo.Usuarios;

/**
 *
 * @author GCARO
 */
public interface datosCrud {

   public boolean validarUsuario(String usuario, String clave);

    public int getPerfil(String usuario);

    public String cambioclave(String usuario, String clave);

    public int posicionUsuario(String usuario);

    public int posicionProduco(String producto);

    public int posicionCliente(String cliente);

    public String agregarUsuario(Usuarios miUsuario);

    public String agregarProducto(Productos miProducto);

    public String agregarCliente(Clientes miCliente);

    public String modificarUsuario(Usuarios miUsuario);

    public String modificarProducto(Productos miProducto);

    public String modificarCliente(Clientes miCliente);

    public String borrarUsuario(String pos);

    public String borrarProducto(int pos);

    public String borrarCliente(int pos);



    public void cargarusuarios();

    public void cargarproductos();

    public void cargarclientes();

   

}
