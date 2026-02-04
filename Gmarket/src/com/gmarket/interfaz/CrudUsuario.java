/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaz;

import com.gmarket.pojos.Usuario;

/**
 *
 * @author Lenovo
 */
public interface CrudUsuario {

    public int numerousuarios();

    public Usuario[] getUsuarios();

    public boolean validarUsuario(String usuario, String clave);

    public int posicionUsuario(String usuario);

    public String agregarUsuario(Usuario miUsuario);

    public String modificarUsuario(Usuario miUsuario, int pos);

    public String borrarUsuario(int pos);

    public void GrabarUsuarios();



}
