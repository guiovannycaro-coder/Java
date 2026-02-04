/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.interfaces;

import com.facturacion.models.Cliente;
import com.facturacion.models.Producto;
import com.facturacion.models.Usuario;

/**
 *
 * @author GCARO
 */
public interface datosCrud {

    public boolean validarUsuario(String usuario, String clave);

    public int getPerfil(String usuario);

    public void cambioclave(String usuario, String clave);

    public int posicionUsuario(String usuario);

    public int posicionProduco(String producto);

    public int posicionCliente(String cliente);

    public String agregarUsuario(Usuario miUsuario);

    public String agregarProducto(Producto miProducto);

    public String agregarCliente(Cliente miCliente);

    public String modificarUsuario(Usuario miUsuario, int pos);

    public String modificarProducto(Producto miProducto, int pos);

    public String modificarCliente(Cliente miCliente, int pos);

    public String borrarUsuario(int pos);

    public String borrarProducto(int pos);

    public String borrarCliente(int pos);

    public void GrabarTodo();

    public void GrabarUsuarios();

    public void GrabarClientes();

    public void GrabarProductos();

    public void cargarusuarios();

    public void cargarproductos();

    public void cargarclientes();

    public void cargarConfiguracion();

    public void GrabarConfiguracion();

}
