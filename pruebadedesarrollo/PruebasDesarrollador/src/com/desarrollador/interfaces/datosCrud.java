/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.desarrollador.interfaces;

import com.desarrollador.clases.Clientes;
import com.desarrollador.clases.Peliculas;
import com.desarrollador.clases.Usuarios;

/**
 *
 * @author Lenovo
 */
public interface  datosCrud {
        public boolean validarUsuario(String usuario, String clave);

    public int getPerfil(String usuario);

    public void cambioclave(String usuario, String clave);

    public int posicionUsuario(String usuario);

    public int posicionPelicula(String pelicula);

    public int posicionCliente(String cliente);

    public String agregarUsuario(Usuarios miUsuario);

    public String agregarPelicula(Peliculas miPelicula);

    public String agregarCliente(Clientes miCliente);

    public String modificarUsuario(Usuarios miUsuario, int pos);

    public String modificarPelicula(Peliculas  miPelicula, int pos);

    public String modificarCliente(Clientes miCliente, int pos);

    public String borrarUsuario(int pos);

    public String borrarPelicula(int pos);

    public String borrarCliente(int pos);

    public void GrabarTodo();

    public void GrabarUsuarios();

    public void GrabarClientes();

    public void GrabarPeliculas();

    public void cargarusuarios();

    public void cargarpeliculas();

    public void cargarclientes();

    public void cargarConfiguracion();

    public void GrabarConfiguracion();
}
